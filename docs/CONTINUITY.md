# Continuidad del proyecto

## Objetivo

Desarrollar extensiones independientes de CloudStream, priorizando contenido en español latinoamericano. El proyecto es independiente de Film App y mantiene documentación técnica persistente.

## Rama y estado al 2026-12-02

- Rama autorizada: main.
- HEAD antes de esta actualización documental: 8e426af487918c4343ee8b0a325efe2ca1daa834.
- Último commit de código verificado por CI #26: 8e426af487918c4343ee8b0a325efe2ca1daa834.
- CI #17 (run 46831479807): success para endurecimiento inicial; artefacto ID 15581085183.
- CI #23 (run 46832930417): fallo por escape Kotlin no válido; corregido.
- CI #24 (run 46833154074): success; pruebas y build; artefacto ID 15581240922.
- CI #25 (run 46833423959): fallo de una prueba de licencia que detectó path traversal normalizado.
- CI #26 (run 46833592567): success; pruebas unitarias, compilación, recolección y subida; artefacto ID 15581138988.
- El ZIP de CI #26 fue descargado e inspeccionado: contiene ExampleCatalog.cs3 y plugins.json. El .cs3 contiene manifest.json y classes.dex; manifiesto: com.sylphra.latino.ExampleCatalogPlugin, versión 2.
- La política CatalogPolicy.kt tiene 9 pruebas unitarias automatizadas.
- No se ha probado instalación ni búsqueda dentro de CloudStream.
- No existe reproducción de vídeo.

## Decisiones

- Cada proveedor se mantendrá aislado.
- Catálogo, metadatos, episodios y reproducción serán capas diferenciadas.
- La prioridad es español latinoamericano, no español genérico ni castellano de España.
- Orden de reproducción futuro: español latinoamericano > inglés > no ofrecer castellano de España como sustituto automático.
- Solo se acepta una variante latinoamericana cuando los metadatos declaran una región/código inequívoco (por ejemplo, es-419, es-MX, es-AR, es-BO) o una etiqueta explícita equivalente.
- spa, es, Spanish o «castellano» sin región no prueban variante latinoamericana; es-ES y es-GQ se excluyen.
- Internet Archive prefiere códigos MARC21 en language; el filtro regional estricto puede producir pocos o ningún resultado. No se relajará con inferencias.
- País de producción o país de origen no prueba idioma de doblaje. Metadatos regionales tampoco prueban una pista de audio real.
- Las referencias del APK Film App 5.0.6 son inventario de investigación, no prueba de endpoints operativos ni permiso de uso.
- Solo se integrarán fuentes autorizadas, APIs oficiales, contenido público con derechos verificables o servicios propios.
- No se afirmará que una extensión funciona hasta compilarla y probarla en CloudStream.

## Cambios aplicados

- Estructura Gradle multi-módulo y CI.
- ExampleCatalog implementa búsqueda y fichas de películas de Internet Archive, filtradas por metadatos explícitos de español latinoamericano; no aplica filtro de licencia.
- Filtro regional explícito; excluye español genérico, es-ES y es-GQ.
- CatalogPolicy.kt separa validaciones puras y construcción de consultas.
- URLs de detalle de archive.org e identificadores validados estrictamente.
- Se retiró la comprobación de licencia de la consulta y de las fichas; se mantienen las validaciones de identificador, URL, consulta e idioma.
- Consultas Lucene escapadas; longitud limitada a 120 caracteres.
- 9 pruebas unitarias JUnit ejecutadas antes del empaquetado en CI.
- No se implementa reproducción: loadLinks() devuelve false.

## Historial de CI

- CI #1: fallo por accessor implementation.
- CI #2: fallo por metadata Kotlin; se actualizó Kotlin Gradle Plugin a 2.3.0 y Gradle CI a 8.12.
- CI #3 (run 46824573814): éxito para el scaffold previo.
- CI #6 (run 46825717722): fallo por import faltante com.lagradost.cloudstream3.app; corregido.
- CI #7 (run 46826069078): fallo por falta de NiceHttp; corregido añadiendo com.github.Blatzar:NiceHttp:0.4.11.
- CI #10 (run 46826221163): éxito.
- CI #11 (run 46826884000): éxito.
- CI #12 (run 46827126042): éxito.
- CI #13–#15: canceladas por commits consecutivos.
- CI #16 (run 46831345917): fallo por escape Kotlin; corregido.
- CI #17 (run 46831479807): éxito.
- CI #23 (run 46832930417): fallo por escape Kotlin en CatalogPolicy; corregido.
- CI #24 (run 46833154074): éxito; pruebas y build.
- CI #25 (run 46833423959): una prueba falló y reveló normalización de ruta no canónica.
- CI #26 (run 46833592567): éxito con validación rawPath exacta, pruebas y build.

## Distribución pública (actualización 2026-12-02)

- Se confirmó que CloudStream necesita una URL pública al manifiesto del repositorio, no la página HTML del repositorio GitHub.
- Se decidió mantener este repositorio privado y separar la distribución en `sylphie07/Sylphra-Latino-Extensions-Repo`.
- La integración GitHub conectada no ofrece una acción de creación de repositorios; se requiere crear ese repositorio público manualmente desde la cuenta propietaria.
- La especificación del manifiesto y el procedimiento quedan en `docs/PUBLISHING.md`.
- No se ha publicado ningún archivo ni se ha probado la instalación. No afirmar que el repositorio de distribución existe.

## Distribución pública — estado 2026-12-02

- El repositorio público `Sylphra-Latino-Extensions-Repo` ya existe y está inicializado.
- `repo.json`, `plugins.json` y `README.md` publicados y verificados.
- El `.cs3` CI #26 fue recuperado y su hash/tamaño comprobados, pero falta subir el archivo binario `ExampleCatalog.cs3` al repo público.
- La URL raw de `repo.json` responde JSON correcto; la instalación no se considera verificada hasta que el `.cs3` esté publicado y CloudStream lo instale.
- Archivo preparado para carga: `/mnt/data/ExampleCatalog.cs3` (12,694 bytes).

## Próximos pasos

1. Instalar el .cs3 en CloudStream y verificar que aparece el proveedor.
2. Probar búsqueda/ficha con registros reales de Internet Archive; el campo language puede no contener región.
3. Evaluar fuentes autorizadas que expongan variante regional y pistas de audio verificables.
4. Implementar selección de audio latino > inglés solo cuando las pistas puedan identificarse.
5. No añadir reproducción ni extractores de sitios no autorizados.

## Restricciones conocidas

La integración actual es solo catálogo/metadata. Los registros y licencias son declaraciones de Internet Archive/uploader y requieren revisión de cada elemento. La lista de dominios de Film App sigue sin estar verificada. El filtro regional depende de metadatos explícitos y puede producir pocos o ningún resultado.


## Cambio de política de catálogo — 2026-12-02

- Solicitud del usuario: retirar la comprobación CC0/Public Domain Mark y conservar el filtro estricto de español latinoamericano.
- Contexto aclarado: el usuario se refiere a páginas de acceso gratuito financiadas mediante anuncios. Esa condición no acredita dominio público ni derechos de redistribución.
- Cambio de código aplicado: la consulta de Internet Archive ya no filtra por licenseurl; search() y load() ya no rechazan registros por licencia.
- Se conserva el filtro regional explícito y las validaciones de identificador, URL HTTPS canónica y consulta Lucene.
- Alcance sin cambios: catálogo de metadatos únicamente; loadLinks() continúa devolviendo false. No se extraen ni reproducen archivos de vídeo.
- Verificación pendiente: CI y pruebas unitarias tras el cambio; todavía no se ha generado un nuevo .cs3.


## Corrección CI #30 — 2026-12-03

- CI #30 falló en `CatalogPolicy.kt`: durante la retirada del validador de licencias también se eliminaron accidentalmente `isLatinAmericanSpanish()` y `escapeLucenePhrase()`.
- Se restauró `CatalogPolicy.kt` desde el último commit previamente verificado (#26), retirando únicamente la lista/función de licencias y la cláusula `licenseurl` de la consulta/campos.
- Commit correctivo: `d66379b9f90924a1bcccecd0b17f3e8603a7da18`.
- La validación regional y el escape Lucene quedan restaurados; compilación/pruebas del commit correctivo aún no verificadas por CI.


## Corrección adicional de CatalogPolicy — 2026-12-03

- Revisión del estado real de `main` detectó que el commit correctivo anterior `d66379b` seguía sin incluir `isLatinAmericanSpanish()` ni `escapeLucenePhrase()`; por tanto, no corregía el error de compilación.
- Se reconstruyó `CatalogPolicy.kt` desde el último archivo verificado por CI #26, retirando solo `allowedLicensePaths`, `isAllowedLicense()`, el fragmento Lucene de licencia y el campo `licenseurl`.
- Se conservaron las funciones de validación regional, escape Lucene, validación de identificadores y validación de URL canónica.
- Commit aplicado: `0ac961b685bc948098a89c6d361d0fd05f2d8b5b`.
- CI asociado: run `47185822012`, estado queued al registrar esta nota. No hay resultado de compilación todavía.


## Actualización de continuidad — 2026-12-03

- HEAD real de main al iniciar esta sesión: cadc662e9dec0dba3b0a54324cf52cafe5dc7dd3. Rama autorizada: main.
- CI #31, run 47185822012, commit 0ac961b685bc948098a89c6d361d0fd05f2d8b5b: success. Pruebas y compilación completadas.
- El usuario probó el proveedor en CloudStream. El plugin carga y ejecuta las búsquedas de prueba, pero el test reporta "did not return any search responses".
- Causa probable: el filtro exige región latinoamericana explícita, pero Internet Archive suele usar códigos genéricos como spa. No relajar el filtro ni etiquetar audio sin evidencia.
- Decisión: migrar el catálogo principal a la API oficial de TMDB para metadatos, manteniendo Internet Archive como proveedor secundario. TMDB no verifica pistas de audio ni proporciona streams.
- Las referencias de Film App (allpeliculas, pelishouse, repelis, cinetux, pelispedia, pelisxd, rexpelis, pelisplay, waaw y dooood) siguen siendo referencias estáticas sin endpoints activos ni permiso de reutilización acreditados. No se implementarán extractores de contenido protegido sin autorización.
- Bloqueo para la integración TMDB: se necesita una credencial API que el usuario deberá crear/configurar como secreto; no debe compartirse en el chat ni añadirse al código.
- No se modificó código en esta sesión. La estrategia y el diagnóstico quedan documentados; TMDB aún no está implementado.


## Migración a TMDB — 2026-12-03

- Rama autorizada: main.
- Estado inspeccionado al inicio: HEAD 7a465b2473f6a6464e1d303aefbd8e3083b53038; una sola rama main; CI #31 (run 47185822012) success.
- Decisión del usuario: eliminar Internet Archive porque genera más problemas que soluciones y continuar con TMDB.
- Código aplicado: CatalogPolicy.kt reescrito para construir URLs oficiales TMDB, locale es-MX, validación de IDs, imágenes y años.
- Código aplicado: ExampleCatalogProvider.kt reemplazado por proveedor TMDB con búsqueda multi, fichas de películas/series y consulta de temporadas/episodios. loadLinks() permanece false.
- Código aplicado: ExampleCatalogPlugin.kt añade diálogo de configuración para API Read Access Token y lo guarda en SharedPreferences local; TmdbSettings.kt mantiene el valor en memoria.
- Tests reemplazados por pruebas unitarias de URL de búsqueda, IDs/tipos, rutas de imagen y fechas.
- Módulo actualizado a versión 3 y soporte Movie/TvSeries.
- Documentación actualizada: README, ARCHITECTURE, PROVIDERS y SECURITY.
- Credencial pendiente: el usuario debe solicitar su TMDB API Read Access Token y configurarlo en los ajustes del plugin después de instalarlo. No compartirlo en el chat ni en Git.
- Límites: es-MX localiza metadatos, no certifica doblaje latino. No hay enlaces de reproducción ni verificación de audio.
- CI posterior a los cambios de código: pendiente de inspección; no declarar compilación verificada hasta revisar el run.


## Corrección CI #37 — 2026-12-03
- Fallo real localizado en compilación Kotlin, no en tests: propiedad `singleLine` no existe para EditText en este contexto y faltaba importar `ExtractorLink` desde `com.lagradost.cloudstream3.utils`.
- Corregido: `maxLines = 1` y el import explícito.
- Commits aplicados: a68f5c01275b3385c9390113080655cc023e0cb7 y 241f2221430a68414eae9b0e128aca7c12aafeb2.
- Pendiente: inspeccionar el CI disparado por el segundo commit. No hay todavía evidencia de compilación correcta.


## Diagnóstico pendiente de carga TMDB — 2026-12-03

- Estado de partida verificado: rama autorizada `main`, HEAD `aab9c31c4e307b2c251f8e4a090722d74492c43e`; CI #39 (`47191143188`) success para commit `241f2221430a68414eae9b0e128aca7c12aafeb2`. Los commits posteriores inmediatos solo documentaron el CI #37.
- El usuario instaló ExampleCatalog v3, configuró el API Read Access Token y CloudStream sigue reportando `Returned null loadResponse` en URLs `/3/tv/{id}?language=es-MX`.
- Revisión del código: URL generada por `CatalogPolicy.detailsUrl()` coincide con la expresión regular de `load()`; el bloque catch silencioso convertía cualquier excepción HTTP, autenticación o parseo en null sin diagnóstico.
- Cambio aplicado: commit `df2d774ab827c4100e0b5c905e99b6054e562ab3` registra excepción con `logError(e)` y lanza `ErrorLoadingException` con mensaje para diagnóstico. No afirmar que corrige la causa raíz.
- CI disparado por el commit de diagnóstico: pendiente de resultado.
- Próximo paso: esperar CI success, publicar el nuevo `.cs3` y pedir al usuario ejecutar Test; recopilar el error detallado sin exponer el token. Si la respuesta es HTTP 401, comprobar token Read Access y regenerarlo si fue expuesto; si 404, revisar ID/ruta; si 429/5xx, tratar rate limit/servicio. Nunca registrar cabeceras Authorization.
- No cambiar arquitectura ni modificar el manifiesto público hasta tener diagnóstico HTTP real.


## Estado: corregir URL de temporadas TMDB — 2026-12-03

- Error de CloudStream: `Expected URL scheme 'http' or 'https' but no scheme was found for com.sy...`; búsqueda ya funciona.
- Causa raíz confirmada: interpolación Kotlin incorrecta `$CatalogPolicy.API_BASE` en URL de temporadas.
- Cambio aplicado en `ExampleCatalogProvider.kt`, commit `51c4eeb4d99952e003ff8f4e52f186bd744b979c`, ahora usa `${CatalogPolicy.API_BASE}`.
- Estado: código corregido, CI y prueba real pendientes. No publicar nuevo `.cs3` hasta CI exitoso.

## Continuidad — paquete CI #41 publicado — 2026-12-03

- CI #41 del commit 51c4eeb4d99952e003ff8f4e52f186bd744b979c finalizó correctamente.
- Usuario subió ExampleCatalog.cs3 al repo público. Verificación exacta: Git blob SHA remoto 27609bbbce78f82449813a371100b3f0a7fc7114, coincide con CI #41; tamaño 16.721 bytes.
- SHA-256: c362c0834e0ca9d913b3738e09925ac2bfe4090e32613a626c9e303273310edc.
- Manifiesto público plugins-20261203.json actualizado con hash/tamaño correctos, commit c41bab3eef5069fdeb07d3e5ea20c0b36563bc53; repo.json sigue apuntando a ese manifiesto.
- Código de corrección de URL temporadas ya compilado; falta validación en CloudStream. Próximo paso: refrescar repo, actualizar plugin y ejecutar test. No afirmar carga de temporadas correcta hasta prueba real.


## Acceso temporal público — 2026-12-03

- El usuario confirmó que cambió temporalmente a público el repositorio fuente `sylphie07/Sylphra-Latino-Extensions` para permitir revisión directa.
- Verificación GitHub: `private=false`, rama predeterminada `main`; única rama visible `main`.
- HEAD inspeccionado: `84932c46d333f8a9c89d113719d26790eddfc637`.
- Últimos commits: dos commits documentales de verificación de CI #41; último cambio de código relevante: `51c4eeb4d99952e003ff8f4e52f186bd744b979c`, que corrige la interpolación de la URL de temporadas.
- CI #41 (run `47206703825`) completado con `success` para ese commit. No hay ejecución posterior de código; commits de documentación no disparan el workflow por `paths-ignore`.
- Se inspeccionaron continuidad, registro de desarrollo, arquitectura, proveedores, seguridad, compilación, proveedor Kotlin, configuración Gradle, settings TMDB y workflow.
- Estado real: TMDB implementa búsqueda, fichas y episodios; `loadLinks()` sigue devolviendo `false`. No hay proveedor de reproducción.
- `data` para películas es la URL de detalle TMDB; para episodios usa `tmdbId|seasonNumber|episodeNumber|episodeId`.
- La configuración activa de token se guarda localmente en CloudStream; no pedir al usuario que comparta el token.
- La inspección de los archivos activos no sustituye una auditoría completa del historial Git. Antes de volver a privado, revisar también historial por secretos, Actions logs/artifacts y cualquier dato personal.
- No se modificó código en esta revisión. Próximo paso: decidir la integración de fuentes de reproducción con autorización verificable; no alterar el catálogo TMDB estable.


## Base de reproducción — rama playback-foundation — 2026-12-08

- Autorización del usuario: crear una rama de trabajo y aplicar la base técnica, sin modificar ni fusionar `main`.
- Inspección previa: repositorio público, permisos de escritura confirmados; rama predeterminada `main`; HEAD de partida `a095960e9836e4d23a0dc0f7bc59bf1f52ea1362`. La rama `playback-foundation` no existía y fue creada desde ese HEAD.
- Documentación inspeccionada: continuidad, registro de desarrollo, arquitectura, proveedores, seguridad y compilación/pruebas. También se revisaron proveedor TMDB, política de catálogo, plugin, ajustes, tests, Gradle y workflow.
- Estado funcional de partida: catálogo TMDB operativo según la última evidencia registrada; películas guardan URL de detalle y episodios usan `tmdbId|seasonNumber|episodeNumber|episodeId`; `loadLinks()` devolvía false.
- Cambios aplicados en esta rama:
  - Añadido `PlaybackRequest.kt` con modelo normalizado de película/episodio y campos opcionales title/year/season/episode/tmdbEpisodeId/imdbId.
  - Añadido `PlaybackDataParser.kt` para interpretar los dos formatos de datos ya existentes sin alterar `search()`, `load()` ni la estructura de los episodios.
  - Añadido `PlaybackProvider.kt` como contrato para futuras fuentes con autorización verificable.
  - Añadido `PlaybackRegistry.kt` con aislamiento de errores, propagación de cancelación y retorno true solo cuando se emite al menos un ExtractorLink.
  - Actualizado `ExampleCatalogProvider.loadLinks()` para parsear la entrada y delegar en el registro.
  - Añadidos tests unitarios del parser.
- No se ha registrado ningún PlaybackProvider concreto. El registro inicia vacío; por tanto, `loadLinks()` seguirá devolviendo false hasta integrar una fuente autorizada.
- No se implementaron extractores, scraping, bypass de DRM/autenticación ni reproducción desde dominios no verificados.
- No se cambió el token TMDB ni se añadieron credenciales.
- Estado de verificación al registrar: cambios aplicados en GitHub; compilación y tests pendientes de CI. No afirmar que compila hasta revisar el workflow.
- Próximos pasos: ejecutar CI mediante PR de borrador contra main; corregir únicamente errores demostrados; revisar el diff; no fusionar sin autorización expresa.
