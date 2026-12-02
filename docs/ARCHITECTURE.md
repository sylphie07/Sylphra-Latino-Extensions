# Arquitectura

## Objetivo

Desarrollar extensiones independientes de CloudStream priorizando contenido en español latinoamericano. El español genérico no se considerará latino por defecto y no se priorizará el castellano de España.

## Capas

1. **Catálogo:** descubrimiento, búsqueda y fichas.
2. **Metadatos:** títulos, identificadores, sinopsis, imágenes, fechas y puntuaciones.
3. **Episodios:** temporadas, episodios y orden.
4. **Reproducción:** integración con fuentes autorizadas y compatibles con CloudStream.
5. **Preferencias de idioma:** selección de pistas reales según el orden preferido.

## Política regional y de reproducción

Orden de preferencia cuando la fuente permita verificar las pistas disponibles:

1. Español latinoamericano.
2. Inglés.
3. El castellano de España no se ofrece como sustituto automático; si solo existe esa pista y no hay audio latino ni inglés, se considera no disponible para esta preferencia.

- Aceptar metadatos regionales explícitos (por ejemplo, es-419, es-MX, es-AR, es-BO) o etiquetas inequívocas.
- No tratar spa, es, Spanish ni «castellano» sin región como prueba de español latino.
- Excluir es-ES del catálogo latino.
- La región de producción o el país de origen no prueban el idioma del doblaje.
- Los metadatos regionales no prueban la existencia de una pista de audio; antes de prometer audio latino se debe verificar la pista real.
- Si la variante regional no puede verificarse, no etiquetar el contenido como latino.
- El fallback al inglés requiere que el proveedor/reproductor pueda identificar una pista inglesa real; no debe inferirse por el idioma original del título.

## Principios

- No acoplar metadatos a un proveedor de vídeo.
- Cada proveedor debe poder habilitarse o deshabilitarse de forma independiente.
- No considerar una URL estática del APK como proveedor activo.
- No incluir credenciales, tokens ni cookies privadas en el repositorio.
- Registrar evidencia y pruebas antes de marcar una integración como funcional.

## Estado verificado

- La estructura Gradle compila en GitHub Actions.
- CI #10 (run 46826221163), CI #11 (run 46826884000) y CI #12 (run 46827126042) terminaron con éxito.
- El artefacto de CI #12 contiene ExampleCatalog.cs3 y plugins.json; el .cs3 contiene manifest.json y classes.dex.
- ExampleCatalog implementa búsqueda/ficha de Internet Archive con filtro regional estricto y licencias CC0/Public Domain Mark.
- La instalación en CloudStream, la búsqueda real y las pistas de audio aún no están probadas.
- No hay reproducción ni proveedor externo de vídeo implementado.

## Próxima implementación

Validar la instalación y búsqueda en CloudStream. Después, evaluar APIs públicas y fuentes autorizadas que expongan variante regional y pistas de audio verificables. Aplicar el orden latino > inglés y excluir el castellano de España como fallback. Mantener la reproducción fuera del alcance hasta confirmar derechos y enlaces directos permitidos.
