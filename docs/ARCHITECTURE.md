# Arquitectura

## Objetivo

Desarrollar extensiones independientes de CloudStream priorizando contenido en español latinoamericano. El español genérico no se considerará latino por defecto y no se priorizará el castellano de España.

## Capas

1. **Catálogo:** descubrimiento, búsqueda y fichas.
2. **Política de catálogo:** validación pura de idioma, licencias, identificadores, URLs y consultas.
3. **Metadatos:** títulos, identificadores, sinopsis, imágenes, fechas y puntuaciones.
4. **Episodios:** temporadas, episodios y orden.
5. **Reproducción:** integración con fuentes autorizadas y compatibles con CloudStream.
6. **Preferencias de idioma:** selección de pistas reales según el orden preferido.

## Política regional y de reproducción

Orden de preferencia cuando la fuente permita verificar las pistas disponibles:

1. Español latinoamericano.
2. Inglés.
3. El castellano de España no se ofrece como sustituto automático; si solo existe esa pista y no hay audio latino ni inglés, se considera no disponible para esta preferencia.

- Aceptar metadatos regionales explícitos (por ejemplo, es-419, es-MX, es-AR, es-BO) o etiquetas inequívocas.
- No tratar spa, es, Spanish ni «castellano» sin región como prueba de español latino.
- Excluir es-ES y es-GQ del catálogo latino.
- La región de producción o el país de origen no prueban el idioma del doblaje.
- Los metadatos regionales no prueban la existencia de una pista de audio; antes de prometer audio latino se debe verificar la pista real.
- Si la variante regional no puede verificarse, no etiquetar el contenido como latino.
- El fallback al inglés requiere que el proveedor/reproductor pueda identificar una pista inglesa real; no debe inferirse por el idioma original del título.

## Integración Internet Archive

- La búsqueda usa Advanced Search y la ficha usa Metadata API.
- Se aceptan únicamente licencias CC0 1.0/Public Domain Mark 1.0 mediante URI HTTPS canónica de creativecommons.org y ruta raw exacta.
- No se admiten credenciales, puertos explícitos, query strings, fragmentos ni rutas alternativas en URI de licencia.
- Se escapan caracteres especiales Lucene y se normalizan espacios en la frase de búsqueda; las consultas vacías o mayores a 120 caracteres se rechazan.
- Se valida el identificador (1–80 caracteres alfanuméricos, guion o guion bajo) antes de usarlo.
- La URL de detalle debe ser HTTPS en archive.org y coincidir exactamente con /details/{identifier}; se rechazan otros hosts, puertos, query, fragmentos y rutas manipuladas.
- Internet Archive recomienda códigos MARC21 en el campo language; normalmente son genéricos y no regionales. El filtro latino estricto puede producir pocos o ningún resultado. No se sustituye por inferencia geográfica.
- El proveedor solo presenta metadatos; loadLinks() devuelve false.

## Pruebas automatizadas

CatalogPolicy.kt no depende de Android ni de CloudStream. CatalogPolicyTest.kt cubre idioma regional, exclusiones, licencias, identificadores, URLs, escape Lucene y límites de consulta. GitHub Actions ejecuta :ExampleCatalog:test antes de empaquetar el plugin.

## Estado verificado

- CI #26 (run 46833592567) terminó con success para el código de commit 8e426af487918c4343ee8b0a325efe2ca1daa834.
- En CI #26 pasaron las pruebas unitarias y los pasos de compilación, recolección y subida del artefacto.
- El artefacto #26 contiene ExampleCatalog.cs3 y plugins.json; el .cs3 contiene manifest.json y classes.dex.
- La instalación en CloudStream, la búsqueda real y las pistas de audio aún no están probadas.
- No hay reproducción ni proveedor externo de vídeo implementado.

## Próxima implementación

Validar instalación y búsqueda en CloudStream. Después, evaluar APIs públicas y fuentes autorizadas que expongan variante regional y pistas de audio verificables. Mantener la reproducción fuera del alcance hasta confirmar derechos y enlaces directos permitidos.
