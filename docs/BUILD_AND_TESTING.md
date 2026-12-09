# Compilación y pruebas

## CI

El workflow .github/workflows/build.yml compila en GitHub Actions con JDK 17 y Gradle 8.12. Publica los archivos generados como artefacto de la ejecución; no hace push automático a ramas. Los cambios limitados a Markdown/documentación se excluyen de la ejecución automática.

Orden:
1. Ejecutar pruebas unitarias: gradle :ExampleCatalog:test --stacktrace.
2. Compilar plugins y metadata: gradle make makePluginsJson --stacktrace.
3. Recoger archivos .cs3 y plugins.json.
4. Subir el artefacto sylphra-latino-extensions.

## Proveedor actual
- ExampleCatalog v3 utiliza TMDB API v3 para búsqueda multi de películas y series.
- Metadatos localizados en es-MX.
- La carga de series consulta temporadas y episodios.
- El API Read Access Token se configura en los ajustes del plugin; no se almacena en Git.
- Internet Archive fue retirado.
- loadLinks() devuelve false: no hay reproducción.

## Pruebas unitarias
CatalogPolicyTest.kt cubre:
- Construcción de URL de búsqueda multi con language=es-MX.
- Rechazo de consultas vacías o mayores a 120 caracteres.
- Validación de tipo e ID para URL de detalle.
- Validación de paths de imágenes TMDB.
- Extracción de año desde fecha ISO.

## Verificación pendiente
- CI posterior a la migración TMDB.
- Instalación del .cs3 en CloudStream.
- Configuración del token desde los ajustes del plugin.
- Búsquedas reales de películas y series.
- Carga de fichas, temporadas y episodios.
- La localización es-MX no demuestra que exista audio latino.
- No hay reproducción ni verificación de pistas de audio.

## Historial anterior
- CI #31 (run 47185822012): success para el proveedor anterior basado en Internet Archive. Ese resultado no valida el código TMDB posterior.


## Actualización CI — 2026-12-03
- El CI #37 terminó en failure al compilar Kotlin; los tests y el empaquetado no se ejecutaron.
- Se corrigieron dos errores de compilación en ExampleCatalogPlugin.kt y ExampleCatalogProvider.kt.
- La nueva ejecución tras estos commits queda pendiente de verificación.


## Fundación de reproducción (rama playback-foundation)
- Se añadió `PlaybackDataParserTest.kt` para los formatos existentes de película y episodio y sus entradas inválidas.
- El parser es Kotlin puro; los tests se ejecutan junto con `gradle :ExampleCatalog:test --stacktrace`.
- `loadLinks()` delega en `PlaybackRegistry`. Sin proveedores registrados, devuelve false.
- La compilación y los tests de esta rama quedan pendientes de CI. El workflow se dispara por pull_request hacia main; push a ramas distintas de main no lo dispara.
