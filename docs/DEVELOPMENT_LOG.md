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
