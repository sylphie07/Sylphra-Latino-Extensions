# Arquitectura

## Objetivo

Desarrollar extensiones independientes de CloudStream priorizando contenido en español latinoamericano. El español genérico no se considerará latino por defecto y no se priorizará el castellano de España.

## Capas

1. **Catálogo:** descubrimiento, búsqueda y fichas.
2. **Metadatos:** títulos, identificadores, sinopsis, imágenes, fechas y puntuaciones.
3. **Episodios:** temporadas, episodios y orden.
4. **Reproducción:** integración con fuentes autorizadas y compatibles con CloudStream.
5. **Preferencias de idioma:** priorizar pistas de audio latino verificadas; usar subtítulos latinoamericanos cuando el audio no esté disponible y el usuario pueda distinguirlos.

## Política regional de idioma

- Aceptar únicamente etiquetas/códigos que identifiquen explícitamente una variante latinoamericana (por ejemplo, `es-419`, `es-MX`, `es-AR`, `es-BO`).
- No tratar `spa`, `es`, `Spanish` ni «castellano» sin región como prueba de español latino.
- Excluir `es-ES` del catálogo latino.
- La región de producción o el país de origen no prueban el idioma del doblaje.
- Los metadatos declarados no prueban la existencia de una pista de audio; antes de prometer audio latino se debe verificar la pista real del medio.
- Si la variante regional no puede verificarse, no etiquetar el contenido como latino.

## Principios

- No acoplar metadatos a un proveedor de vídeo.
- Cada proveedor debe poder habilitarse o deshabilitarse de forma independiente.
- No considerar una URL estática del APK como proveedor activo.
- No incluir credenciales, tokens ni cookies privadas en el repositorio.
- Registrar evidencia y pruebas antes de marcar una integración como funcional.

## Estado verificado

- La estructura Gradle compila en GitHub Actions.
- CI #10 (run 46826221163) terminó con éxito y subió el artefacto del plugin.
- ExampleCatalog implementa búsqueda/ficha de Internet Archive con filtro regional estricto y licencias CC0/Public Domain Mark.
- La instalación en CloudStream, la búsqueda real y las pistas de audio aún no están probadas.
- No hay reproducción ni proveedor externo de vídeo implementado.

## Próxima implementación

Validar la instalación y búsqueda en CloudStream. Después, evaluar APIs públicas y fuentes autorizadas que expongan metadatos de idioma regional y, si se ofrece reproducción, pistas de audio verificables. Mantener la reproducción fuera del alcance hasta confirmar derechos y enlaces directos permitidos.
