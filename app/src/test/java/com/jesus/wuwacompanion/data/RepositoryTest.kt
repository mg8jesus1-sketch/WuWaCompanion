package com.jesus.wuwacompanion.data

import com.google.gson.Gson
import com.jesus.wuwacompanion.data.repository.DataResult
import com.jesus.wuwacompanion.data.repository.EchoRepository
import com.jesus.wuwacompanion.data.repository.ResonatorRepository
import com.jesus.wuwacompanion.data.repository.SafeApiCall
import com.jesus.wuwacompanion.model.AppError
import com.jesus.wuwacompanion.model.ResonatorFilter
import kotlinx.coroutines.test.runTest
import mockwebserver3.MockResponse
import mockwebserver3.MockWebServer
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/** Pruebas de la capa de datos con respuestas JSON con el mismo formato que wuwa-api. */
class RepositoryTest {
    private val server = MockWebServer()
    private lateinit var resonators: ResonatorRepository
    private lateinit var echoes: EchoRepository

    @Before
    fun setUp() {
        server.start()
        val api = testApi(server.url("/api/").toString())
        val safe = SafeApiCall(Gson())
        resonators = ResonatorRepository(api, safe)
        echoes = EchoRepository(api, safe)
    }

    @After
    fun tearDown() = server.close()

    private fun enqueue(code: Int, body: String) =
        server.enqueue(MockResponse.Builder().code(code).body(body).addHeader("Content-Type", "application/json").build())

    @Test
    fun `lista de resonadores se mapea y envia los filtros como query`() = runTest {
        enqueue(
            200,
            """{"count":1,"results":[{"id":"jiyan","name":"Jiyan","attribute":"Aero","weapon":"Broadblade",
               "rarity":5,"class":"Mutant","birthday":"Unknown","quote":"q","description":"d",
               "imageUrl":"https://x/y.png","skills":[],"version":"1.0"}]}""",
        )
        val result = resonators.getResonators(ResonatorFilter(search = " jiy ", attribute = "Aero", rarity = 5))

        val request = server.takeRequest()
        assertEquals("/api/resonators?search=jiy&attribute=Aero&rarity=5", request.target)
        val list = (result as DataResult.Success).data
        assertEquals("jiyan", list.single().id)
        assertEquals("Mutant", list.single().resonatorClass)
    }

    @Test
    fun `campos ausentes se convierten en valores por defecto`() = runTest {
        enqueue(200, """{"id":"x","name":"X"}""")
        val r = (resonators.getResonator("x") as DataResult.Success).data
        assertEquals("Unknown", r.attribute)
        assertEquals(0, r.rarity)
        assertTrue(r.skills.isEmpty())
    }

    @Test
    fun `404 de la API se convierte en AppError Api con su codigo`() = runTest {
        enqueue(404, """{"error":{"code":"NOT_FOUND","message":"Resonador no encontrado"}}""")
        val error = (resonators.getResonator("nada") as DataResult.Failure).error
        assertEquals(AppError.Api(404, "NOT_FOUND", "Resonador no encontrado"), error)
    }

    @Test
    fun `401 UNAUTHORIZED se convierte en AppError Unauthorized`() = runTest {
        enqueue(401, """{"error":{"code":"UNAUTHORIZED","message":"Token inválido o caducado"}}""")
        val error = (resonators.getResonator("x") as DataResult.Failure).error
        assertEquals(AppError.Unauthorized, error)
    }

    @Test
    fun `servidor apagado se convierte en AppError Network`() = runTest {
        val url = server.url("/api/").toString()
        server.close()
        val repo = ResonatorRepository(testApi(url), SafeApiCall(Gson()))
        assertEquals(AppError.Network, (repo.getResonators() as DataResult.Failure).error)
    }

    @Test
    fun `efectos de eco se ordenan por numero de piezas`() = runTest {
        enqueue(
            200,
            """{"count":1,"results":[{"id":"e","name":"E","rarity":5,
               "stats":{"hp":1,"atk":2,"def":3},"effects":{"5piece":"B","2piece":"A"}}]}""",
        )
        val echo = (echoes.getEchoes() as DataResult.Success).data.single()
        assertEquals(listOf(2, 5), echo.effects.map { it.pieces })
        assertEquals(2, echo.stats?.atk)
    }
}
