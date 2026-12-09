# Registro de desarrollo

## 2026-12-02 — Pruebas unitarias y endurecimiento de URLs

### Investigación
- Se extrajo la política de validación a un objeto Kotlin puro para permitir pruebas sin dependencias Android/CloudStream.
- Las pruebas añadidas cubren idiomas, licencias, identificadores, URLs de detalle y sanitización de consultas.
- CI #25 detectó que URI.normalize() podía convertir una ruta de licencia con segmentos de navegación en otra ruta permitida. Aunque el destino normalizado era una ruta CC conocida, la forma no canónica debía rechazarse.

### Cambios aplicados
- Nuevo ExampleCatalog/src/main/kotlin/com/sylphra/latino/CatalogPolicy.kt: funciones puras para validar idiomas, licencias, identificadores, URLs y construir búsquedas.
- Nuevo ExampleCatalog/src/test/kotlin/com/sylphra/latino/CatalogPolicyTest.kt: 9 pruebas unitarias.
- ExampleCatalogProvider.kt: búsqueda y ficha delegan las validaciones en CatalogPolicy; se valida el identificador devuelto por búsqueda y se acepta únicamente la URL canónica de detalle de archive.org.
- La licencia se compara mediante rawPath exacto, sin normalizar segmentos de ruta; se rechaza path traversal y codificación alternativa.
- Consultas vacías o mayores a 120 caracteres se rechazan.
- ExampleCatalog/build.gradle.kts: dependencia JUnit 4.13.2.
- .github/workflows/build.yml: ejecuta :ExampleCatalog:test antes de empaquetar.
- README, arquitectura, proveedores, seguridad, compilación y continuidad actualizados.

### Verificación
- CI #23 (run 46832930417): falló por escape de carácter Kotlin no válido en CatalogPolicy.kt; corregido.
- CI #24 (run 46833154074): success; pruebas unitarias y build completados; artefacto ID 15581240922.
- CI #25 (run 46833423959): 9 pruebas completadas, 1 falló en la validación de rutas de licencia; la prueba detectó el caso traversal.
- CI #26 (run 46833592567): success para commit 8e426af487918c4343ee8b0a325efe2ca1daa834. Pruebas unitarias, build, recolección y subida completados. Artefacto ID 15581138988.
- Artefacto CI #26 descargado e inspeccionado: contiene ExampleCatalog.cs3 y plugins.json; dentro del .cs3 están manifest.json y classes.dex.
- No se ha probado instalación en CloudStream, búsqueda real ni pistas de audio.
- No se ha implementado reproducción ni fallback de audio inglés.

## 2026-12-02 — Endurecimiento del catálogo y validación regional

- Los términos de búsqueda escapan operadores y caracteres especiales Lucene y normalizan espacios.
- Los identificadores se validan antes de consultar Metadata API.
- La licencia exige URI HTTPS de creativecommons.org, sin credenciales, puerto, query ni fragmento y con ruta exacta CC0 1.0 o Public Domain Mark 1.0.
- Se mantiene loadLinks() = false: el proveedor sigue siendo solo catálogo/metadata.

## 2026-12-02 — Integración inicial de catálogo Internet Archive

- Se implementó búsqueda/ficha de Internet Archive con licencias CC0/Public Domain Mark.
- Se corrigieron imports CloudStream y parseo de campos string/array.
- No se implementó reproducción.


## 2026-12-02 — Preparación de distribución CloudStream

- Se inspeccionaron README, continuidad, workflow de build y configuración Gradle en la rama `main`.
- HEAD verificado antes de esta actualización: `86d6ce0d3c42e4d88f0963fc44c90f04249501db`.
- Se confirmó que `plugins.json` no existe en el repositorio fuente; se genera durante `gradle make makePluginsJson` y se recoge en el artefacto CI.
- La configuración Gradle construye metadatos a partir de `GITHUB_REPOSITORY`, por lo que los artefactos actuales apuntan al repositorio privado de desarrollo y no son suficientes para una instalación pública anónima.
- Se documentó el manifiesto de CloudStream y la separación propuesta entre fuente privada y distribución pública.
- Bloqueo: no hay una acción de GitHub disponible en la sesión para crear un repositorio. No se alteró la visibilidad del repositorio privado.
- No se ha publicado ni probado la instalación en CloudStream.


## Estado de distribución — 2026-12-02 (repositorio público inicializado)

- Repositorio público confirmado: https://github.com/sylphie07/Sylphra-Latino-Extensions-Repo (public, rama main).
- Archivos publicados y releídos mediante GitHub: `repo.json`, `plugins.json`, `README.md`.
- URL de instalación preparada: `https://raw.githubusercontent.com/sylphie07/Sylphra-Latino-Extensions-Repo/main/repo.json`.
- Se recuperó el artefacto CI #26 (run 46833592567, artifact 15581138988) y se verificó el paquete `ExampleCatalog.cs3`: 12,694 bytes; SHA-256 `6580a9fc377e2f8b744d4e8ee0a1e66096755f8cd326869cfd8c510f1139ced8`.
- El índice público ya referencia ese hash, tamaño y URL final `.../main/ExampleCatalog.cs3`, pero el paquete binario todavía NO está subido al repositorio público. Por tanto, instalación aún no está lista.
- Se dejó el paquete compilado en el entorno de trabajo como `/mnt/data/ExampleCatalog.cs3` para carga manual al repositorio público. La integración GitHub disponible permite escribir archivos de texto y crear blobs base64, pero no expone una operación directa de carga de archivos binarios desde el archivo local.
- No se ha probado instalación real en CloudStream.
- La extensión es únicamente un catálogo de metadatos de películas de Internet Archive con licencia CC0/Public Domain Mark; no incluye reproducción ni enlaces de streaming.


## 2026-12-02 — Retirada del filtro de licencia

### Motivo y alcance
- El usuario aclaró que por «libre» se refiere a acceso gratuito monetizado con anuncios. Se explicó que eso no demuestra dominio público ni permiso de redistribución.
- Se retira CC0/Public Domain Mark como condición de búsqueda, manteniendo exclusivamente el filtro regional estricto de español latinoamericano para la selección de idioma.
- La integración continúa siendo solo catálogo/metadatos; no se implementan extracción de enlaces, descarga ni reproducción.

### Archivos modificados
- `ExampleCatalog/src/main/kotlin/com/sylphra/latino/CatalogPolicy.kt`: retirada de allowlist de licencias y de la cláusula licenseurl en la consulta Lucene.
- `ExampleCatalog/src/main/kotlin/com/sylphra/latino/ExampleCatalogProvider.kt`: retirada de comprobaciones de licencia en búsqueda y ficha; filtro latino conservado.
- `ExampleCatalog/src/test/kotlin/com/sylphra/latino/CatalogPolicyTest.kt`: prueba de consulta confirma que no incluye licenseurl.
- `docs/ARCHITECTURE.md`, `docs/SECURITY.md`, `docs/PROVIDERS.md`, `README.md`, `docs/CONTINUITY.md`: política y limitaciones documentadas.

### Verificación
- Cambios escritos en `main`; CI posterior y prueba real en CloudStream pendientes.
- No afirmar que la nueva versión está instalada o que el catálogo ya devuelve resultados hasta completar esas pruebas.


## 2026-12-03 — Corrección del fallo CI #30

- Diagnóstico: CI #30 falló en `:ExampleCatalog:compileDebugKotlin` y `:ExampleCatalog:compileReleaseKotlin` porque `CatalogPolicy.kt` ya no contenía `escapeLucenePhrase()`; además faltaba `isLatinAmericanSpanish()`, que seguía siendo invocada por el proveedor.
- Causa: una edición por sustitución demasiado amplia eliminó funciones no relacionadas con la política de licencias.
- Solución aplicada: restaurar el archivo desde el último commit CI-success `8e426af487918c4343ee8b0a325efe2ca1daa834`, retirar solo `allowedLicensePaths`, `isAllowedLicense()`, la cláusula Lucene de licencias y el campo `licenseurl`.
- Commit correctivo: `d66379b9f90924a1bcccecd0b17f3e8603a7da18`.
- Estado: cambios publicados en `main`; falta CI posterior para confirmar compilación y pruebas.


## 2026-12-03 — Reparación completa de CatalogPolicy

- Auditoría posterior del commit `d66379b` encontró que el archivo aún no definía `isLatinAmericanSpanish()` ni `escapeLucenePhrase()`, aunque el proveedor y buildSearchUrl() las invocaban.
- Se comparó con la versión CI-success del commit `8e426af` y se reconstruyó el archivo conservando todos los helpers no relacionados con licencias.
- Se retiraron únicamente la allowlist de licencias, el validador isAllowedLicense(), la condición licenseurl de Lucene y el campo licenseurl de la respuesta.
- Se verificó en el contenido enviado que las funciones regional y Lucene existen y no quedan referencias a licenseurl/isAllowedLicense en CatalogPolicy.kt.
- Commit: `0ac961b685bc948098a89c6d361d0fd05f2d8b5b`.
- CI run `47185822012` fue creado automáticamente y estaba queued en el momento de esta actualización. Resultado pendiente.


## 2026-12-03 — Retirada de Internet Archive y migración inicial a TMDB

### Estado previo
- Rama main; HEAD inicial inspeccionado: 7a465b2473f6a6464e1d303aefbd8e3083b53038.
- CI #31 (run 47185822012) success, pero la prueba real en CloudStream no devolvió respuestas de búsqueda.
- El usuario decidió retirar Internet Archive y usar TMDB como único catálogo de metadatos.

### Cambios aplicados
- `CatalogPolicy.kt`: eliminadas reglas y URLs de archive.org; añadidos builders de búsqueda multi TMDB, URL de detalle movie/tv, URL de imágenes y extracción de año.
- `ExampleCatalogProvider.kt`: reemplazado proveedor Internet Archive por TMDB. Incluye búsqueda de películas/series, carga de fichas, consulta de temporadas/episodios y loadLinks() = false.
- `TmdbSettings.kt`: nuevo estado en memoria para el token.
- `ExampleCatalogPlugin.kt`: diálogo de ajustes para configurar/eliminar el TMDB API Read Access Token; almacenamiento local en SharedPreferences.
- `CatalogPolicyTest.kt`: reemplazadas pruebas de Internet Archive por pruebas de búsqueda, URLs de detalle, imágenes y fechas.
- `ExampleCatalog/build.gradle.kts`: versión 3, soporte Movie/TvSeries y descripción correcta.
- Documentación reemplazada/actualizada: README.md, docs/ARCHITECTURE.md, docs/PROVIDERS.md y docs/SECURITY.md.

### Límites y verificación
- La búsqueda y los metadatos usan language=es-MX. Esto solo localiza textos y no acredita pistas de doblaje latino.
- No hay reproducción, extractor ni detección de audio.
- El token debe introducirse en ajustes del plugin; no se guardó en el repositorio.
- La compilación y las pruebas del nuevo código quedan pendientes del CI posterior. No afirmar éxito hasta inspeccionar el resultado.

### Próximos pasos
1. Revisar CI y corregir errores de compilación o tests.
2. Verificar instalación en CloudStream.
3. Configurar el token desde los ajustes del plugin y probar búsqueda de películas y series.
4. Validar carga de fichas y episodios.
5. Mantener reproducción fuera de alcance hasta identificar fuentes autorizadas.


## 2026-12-03 — Corrección del CI #37

- CI #37 (run 47189504173, commit c4d8e999) falló durante compilación Kotlin, antes de ejecutar tests.
- Errores exactos: `singleLine` no resuelto en ExampleCatalogPlugin.kt; `ExtractorLink` no resuelto y, en consecuencia, `loadLinks` parecía no sobrescribir el método de MainAPI.
- Correcciones aplicadas: reemplazado `singleLine = true` por `maxLines = 1`; importado `com.lagradost.cloudstream3.utils.ExtractorLink`.
- Archivos modificados: ExampleCatalogPlugin.kt y ExampleCatalogProvider.kt.
- Commits: a68f5c0 y 241f222.
- CI posterior a las correcciones: pendiente.


## Diagnóstico de TMDB en CloudStream — 2026-12-03

- El usuario configuró el API Read Access Token en los ajustes del plugin y volvió a ejecutar el test.
- La prueba continúa mostrando `Returned null loadResponse` al cargar los detalles de tres resultados `/3/tv/{id}?language=es-MX`.
- Inspección de `ExampleCatalogProvider.kt`: `load()` capturaba todas las excepciones con `catch (_: Exception) { null }`, ocultando la causa HTTP/JSON y produciendo únicamente el error genérico de CloudStream.
- Cambio aplicado en commit `df2d774ab827c4100e0b5c905e99b6054e562ab3`: importar `logError`, registrar la excepción y lanzar `ErrorLoadingException` con mensaje diagnóstico en lugar de devolver null silenciosamente.
- Este cambio es diagnóstico, no una corrección confirmada de la petición TMDB. Pendiente: CI, nueva instalación y captura del error detallado/log de CloudStream.
- No se ha probado directamente el token ni se debe solicitar al usuario que lo comparta. TMDB documenta Bearer token en la cabecera Authorization para API v3.


## Corrección URL temporadas TMDB — 2026-12-03

- El test de CloudStream ya supera la búsqueda y falla en `load()` con `Expected URL scheme 'http' or 'https' but no scheme was found for com.sy...`.
- Causa raíz confirmada en `ExampleCatalogProvider.kt`: la interpolación Kotlin `"$CatalogPolicy.API_BASE/..."` interpreta `$CatalogPolicy` como el objeto y produce una cadena con el nombre de clase en vez de la base URL.
- Corrección aplicada en commit `51c4eeb4d99952e003ff8f4e52f186bd744b979c`: cambiar a `"${CatalogPolicy.API_BASE}/..."`.
- Pendiente CI, actualizar el `.cs3` y probar carga de series/temporadas. Aún no se ha verificado en ejecución.

## Publicación CI #41 — 2026-12-03

- El usuario confirmó que subió ExampleCatalog.cs3 de CI #41 al repositorio público Sylphra-Latino-Extensions-Repo.
- Verificación binaria mediante Git blob SHA: remoto 27609bbbce78f82449813a371100b3f0a7fc7114, coincide exactamente con el artefacto local CI #41; tamaño 16.721 bytes.
- SHA-256 del artefacto: c362c0834e0ca9d913b3738e09925ac2bfe4090e32613a626c9e303273310edc.
- Actualizado plugins-20261203.json en el repositorio público con hash y tamaño correctos. Commit público c41bab3eef5069fdeb07d3e5ea20c0b36563bc53.
- repo.json verificado: continúa apuntando a plugins-20261203.json.
- Pendiente: usuario refresca repositorio en CloudStream, actualiza ExampleCatalog y vuelve a ejecutar test de carga.


## Revisión del repositorio tras hacerlo público — 2026-12-03

- Usuario confirmó que el repositorio fuente quedó público temporalmente para revisión.
- Se verificó visibilidad pública, rama única `main`, HEAD `84932c46d333f8a9c89d113719d26790eddfc637`.
- Se inspeccionaron documentos técnicos, proveedor principal, configuración Gradle, settings TMDB y workflow CI.
- Se confirmó que CI #41 (run `47206703825`) terminó `success` para el commit de código `51c4eeb4d99952e003ff8f4e52f186bd744b979c`.
- Confirmación del estado funcional: búsqueda/fichas/temporadas/episodios TMDB implementados; `loadLinks()` retorna `false` y no hay reproducción.
- Formatos de `data`: película = URL de detalle TMDB; episodio = `tmdbId|seasonNumber|episodeNumber|episodeId`.
- No se aplicaron cambios de código. La visibilidad pública se mantiene a decisión del usuario.
- Advertencia: revisar historial completo y artefactos/logs antes de volver a privado; revisar solo archivos actuales no garantiza que no existan secretos históricos.


## 2026-12-08 — Fundación de reproducción aislada

### Inspección previa
- Repositorio: `sylphie07/Sylphra-Latino-Extensions`, público, permisos de escritura confirmados.
- Rama base: `main`; HEAD exacto: `a095960e9836e4d23a0dc0f7bc59bf1f52ea1362`.
- La rama `playback-foundation` no existía. Se creó desde el HEAD indicado.
- Se leyeron los documentos técnicos y los archivos de proveedor, ajustes, configuración Gradle, tests y workflow.
- El proveedor TMDB conserva sus formatos de datos actuales; la reproducción no estaba implementada.

### Cambios aplicados
- Añadido `PlaybackRequest.kt`: modelo tipado para película o episodio, con metadatos opcionales.
- Añadido `PlaybackDataParser.kt`: parser estricto para URL de película TMDB y formato de episodio de cuatro campos.
- Añadido `PlaybackProvider.kt`: interfaz de integración para proveedores autorizados.
- Añadido `PlaybackRegistry.kt`: registro de proveedores, ejecución aislada, logging de errores y propagación de CancellationException.
- Actualizado `ExampleCatalogProvider.kt`: `loadLinks()` valida los datos y delega al registro.
- Añadido `PlaybackDataParserTest.kt`: tests de película, episodio, ID de episodio opcional y entradas inválidas.
- No se añadió una fuente concreta. El registro queda vacío y no produce enlaces.

### Verificación
- Commits de archivos creados/actualizados en la rama: `4bf8df3`, `eefee85`, `ecf8bdde`, `c093f33`, `e0b1be4`, `c635854`.
- Resultado CI: pendiente. El workflow admite pull_request hacia main; un push a la rama por sí solo no ejecuta este workflow.
- No se ha instalado ni probado el plugin en CloudStream.
- No se ha fusionado la rama ni modificado main.

### Restricciones y siguientes pasos
- La base no extrae ni reproduce contenido por sí sola.
- No implementar fuentes sin autorización verificable ni eludir DRM, autenticación o controles de acceso.
- Abrir PR de borrador para ejecutar CI, inspeccionar resultados y corregir fallos demostrados.
- Mantener TMDB, credenciales y búsqueda/carga de catálogo sin cambios funcionales.
