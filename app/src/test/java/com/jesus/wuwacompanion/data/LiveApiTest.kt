package com.jesus.wuwacompanion.data

import com.jesus.wuwacompanion.data.remote.dto.LoginRequestDto
import com.jesus.wuwacompanion.data.remote.dto.RegisterRequestDto
import kotlinx.coroutines.test.runTest
import okhttp3.OkHttpClient
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test

/**
 * Prueba contra la API real. Solo se ejecuta si existe la variable WUWA_API_URL,
 * por ejemplo: WUWA_API_URL=http://localhost:3000/api/ ./gradlew testDebugUnitTest
 */
class LiveApiTest {
    private val baseUrl: String? = System.getenv("WUWA_API_URL")

    @Test
    fun `los DTO coinciden con las respuestas reales de wuwa-api`() = runTest {
        assumeTrue("WUWA_API_URL no definida", baseUrl != null)
        val api = testApi(baseUrl!!)

        val resonators = api.getResonators()
        assertTrue(resonators.count > 0)
        assertEquals(resonators.count, resonators.results!!.size)
        val first = resonators.results.first()
        assertEquals(first.name, api.getResonator(first.id).name)

        val weapons = api.getWeapons(type = "Sword")
        assertTrue(weapons.results!!.all { it.type == "Sword" })
        assertTrue(api.getEchoes().results!!.isNotEmpty())
        assertTrue(api.getAttributes().results!!.isNotEmpty())
    }

    @Test
    fun `registro login y favoritos con token`() = runTest {
        assumeTrue("WUWA_API_URL no definida", baseUrl != null)
        val suffix = System.nanoTime()
        val email = "test$suffix@example.com"
        val registered = testApi(baseUrl!!).register(RegisterRequestDto("user$suffix", email, "secreto1"))
        val token = testApi(baseUrl).login(LoginRequestDto(email, "secreto1")).token
        assertEquals(registered.user.email, email)

        val client = OkHttpClient.Builder()
            .addInterceptor(com.jesus.wuwacompanion.data.remote.AuthInterceptor { token })
            .build()
        val authed = testApi(baseUrl, client)
        assertEquals("user$suffix", authed.me().username)
        assertEquals(listOf("jiyan"), authed.addFavorite("jiyan").results!!.map { it.id })
        assertEquals(0, authed.removeFavorite("jiyan").count)
    }
}
