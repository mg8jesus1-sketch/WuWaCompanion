# WuWaCompanion

App Android nativa inspirada en Wuthering Waves, hecha con Kotlin y Jetpack Compose. Consume la API REST propia [wuwa-api](https://github.com/mg8jesus1-sketch/wuwa-api): resonadores, armas, ecos y atributos, con registro, inicio de sesión y favoritos guardados en el servidor.

Proyecto académico sin afiliación con Kuro Games.

## Cómo ejecutarla

1. Arranca la API en tu PC (Node.js 18 o superior):
   ```bash
   git clone https://github.com/mg8jesus1-sketch/wuwa-api.git
   cd wuwa-api
   npm install
   npm start        # http://localhost:3000/api
   ```
2. Abre este proyecto en Android Studio y ejecútalo en el emulador. La app usa `http://10.0.2.2:3000/api/`, que desde el emulador apunta al `localhost` de tu PC.
3. Si usas un móvil físico, cambia la IP en `app/build.gradle.kts` (`BASE_URL`) por la IP de tu PC en la Wi-Fi y añádela a `app/src/main/res/xml/network_security_config.xml`.

## Tecnologías

| | Versión |
| --- | --- |
| Android Gradle Plugin | 9.5.3 (Kotlin integrado) |
| Gradle | 9.6.0 |
| Kotlin | 2.5.0 |
| compileSdk / targetSdk / minSdk | 37.2 / 36 / 26 |
| Jetpack Compose (BOM) + Material 3 | 2026.12.00 |
| Navigation 3 | 1.2.2 |
| Lifecycle (ViewModel, StateFlow en Compose) | 2.11.1 |
| Retrofit + Gson / OkHttp | 3.0.0 / 5.5.1 |
| Coil 3 | 3.7.0 |
| DataStore Preferences | 1.3.0 |
| Corrutinas | 1.11.0 |

Todas las versiones están en `gradle/libs.versions.toml`.

## Arquitectura (MVVM)

```
Compose (ui/screens)  ->  ViewModel (StateFlow<UiState>)  ->  Repository  ->  Retrofit (data/remote)
                                                                      \->  DataStore (data/local)
```

- Las pantallas solo dibujan el estado y envían eventos al ViewModel. No llaman a Retrofit ni contienen lógica de negocio.
- Cada ViewModel expone `StateFlow` de solo lectura y guarda un `MutableStateFlow` privado: una única fuente de verdad por pantalla.
- Los repositorios devuelven `DataResult` (éxito o `AppError`) y convierten DTO en modelos.
- La navegación es una pila de claves de Navigation 3 que vive en `AppNavHost`.

## Qué hay en cada paquete

Paquete base: `com.jesus.wuwacompanion`.

| Paquete | Clases | Responsabilidad |
| --- | --- | --- |
| raíz | `WuWaApplication`, `MainActivity` | Crea el contenedor de dependencias. La Activity instala el splash y muestra `AppNavHost`. |
| `di` | `AppContainer`, `NetworkModule` | Inyección manual: una instancia de cada repositorio. `NetworkModule` construye OkHttp y Retrofit con `BuildConfig.BASE_URL`. |
| `data/remote` | `WuWaApiService`, `AuthInterceptor` | Interfaz Retrofit con los endpoints reales. El interceptor añade `Authorization: Bearer <token>`. |
| `data/remote/dto` | `ResonatorDto`, `WeaponDto`, `EchoDto`, `AttributeDto`, `AuthDtos`, `ListResponseDto`, `ErrorResponseDto` | Copia exacta del JSON de la API, con funciones `toModel()`. |
| `data/local` | `SessionStorage` | Guarda token y usuario con DataStore. |
| `data/repository` | `ResonatorRepository`, `WeaponRepository`, `EchoRepository`, `AuthRepository`, `FavoritesRepository`, `SafeApiCall`, `DataResult` | Acceso a datos. `SafeApiCall` traduce errores HTTP y de red a `AppError`. `FavoritesRepository` mantiene los ids favoritos en un `StateFlow` compartido. |
| `model` | `Resonator`, `Weapon`, `Echo`, `Attribute`, `User`, `ResonatorFilter`, `AppError` | Modelos que usa la UI, independientes del JSON. |
| `uistate` | `UiState` (Loading, Success, Error), `AuthUiState`, `SplashUiState`, `AuthFormState`, `DashboardData`, `ResonatorFilterOptions` | Estados de pantalla como `sealed interface` y mensajes de error en español. |
| `viewmodel` | Un ViewModel por pantalla, `AuthValidator` | Lógica de presentación, búsqueda con espera de 300 ms, filtros, favoritos y validación de formularios. |
| `navigation` | `Routes`, `AppNavigator`, `TopLevelDestination`, `AppNavHost` | Claves de ruta serializables, operaciones sobre la pila, barra inferior y `NavDisplay`. |
| `ui/theme` | `Color`, `Type`, `Theme`, `AttributeIcons` | Tema oscuro, tipografía Cinzel + serif, color e icono por atributo y color por rareza. |
| `ui/components` | `GlowCard`, `RemoteImage`, `ResonatorCard`, `RarityStars`, `AttributeBadge`, `SearchField`, `FilterRow`, `LoadingView`, `ErrorView`, `EmptyView`, `WuWaTopBar`, `FavoriteButton`, `SectionHeader`, `WuWaBackground` | Componentes reutilizables por todas las pantallas. |
| `ui/screens/*` | Una carpeta por pantalla | Cada una tiene un `XScreen` que obtiene su ViewModel y un contenido sin estado, más sus componentes propios. |

## Pantallas

1. **Splash**: comprueba el token guardado con `GET /auth/me` y va a Login o a Inicio.
2. **Login** y 3. **Registro**: validación local con las mismas reglas que la API.
4. **Inicio (Dashboard)**: contadores, resonadores destacados y atributos.
5. **Resonadores**: cuadrícula con búsqueda, filtros por atributo, arma y rareza, y favoritos.
6. **Detalle de resonador**: imagen, datos, cita, descripción y habilidades.
7. **Armas** y 8. **Detalle de arma**: búsqueda, filtro por tipo y estadísticas.
9. **Ecos**: búsqueda y tarjetas desplegables con estadísticas y bonos de conjunto.
10. **Perfil y configuración**: usuario, favoritos, servidor configurado y cierre de sesión.

Todas las pantallas de datos muestran carga, error con botón de reintentar y estado sin resultados.

## Pruebas

```bash
./gradlew testDebugUnitTest
```

- `RepositoryTest`: mapeo de JSON, parámetros de búsqueda y conversión de errores 401, 404 y de red, con MockWebServer.
- `AuthValidatorTest`: reglas de los formularios.
- `LiveApiTest`: llama a la API real. Se activa con la variable `WUWA_API_URL`:
  ```bash
  WUWA_API_URL=http://localhost:3000/api/ ./gradlew testDebugUnitTest
  ```

## Créditos

- Fuente [Cinzel](https://github.com/NDISCOVER/Cinzel) (SIL Open Font License 1.1, ver `licenses/Cinzel-OFL.txt`).

## Limitaciones conocidas

- `targetSdk` es 36 a propósito. Con 37, Android 17 exige el permiso de red local (`ACCESS_LOCAL_NETWORK`) para conectar con `10.0.2.2` o con la IP del PC, y sin él las peticiones caducan.

- Los datos del juego vienen de un conjunto de la comunidad: algunos campos dicen "Unknown" y la mayoría de resonadores no tienen habilidades. La app muestra lo que haya.
- `release` usa la misma `BASE_URL` local hasta que la API se despliegue en un servidor público.

## Login "Mareas del API"

- Usa `POST /api/auth/login` (`{email, password}` → `{token, user}`) y, al abrir la app, `GET /api/auth/me` para validar el token guardado.
- **Recordar sesión** activado: el token se guarda en DataStore y la Splash entra directa al Inicio. Desactivado: el token vive solo en memoria y al cerrar la app hay que volver a entrar.
- Fondo: `app/src/main/res/drawable-nodpi/login_background.png`. Splash: `drawable-nodpi/splash_background.png`.

### Lo que falta en el backend (la UI ya está lista)

| Función | Qué necesita wuwa-api | Qué necesita la app |
|---|---|---|
| Recuperar contraseña | `POST /api/auth/forgot-password {email}` que envíe un código o enlace por correo (requiere un servicio SMTP), y `POST /api/auth/reset-password {token, password}` | Llamar a esos endpoints desde el diálogo de "¿Olvidaste tu contraseña?" |
| Continuar con Google | `POST /api/auth/google {idToken}` que verifique el ID token con Google (`google-auth-library`) y devuelva `{token, user}` como el login normal | Cliente OAuth en Google Cloud (tipo Android con el SHA-1 del keystore + tipo Web), dependencias de Credential Manager (`androidx.credentials`, `googleid`) |

Mientras no existan, los botones muestran un aviso y no simulan ninguna autenticación.
