# Registro de desarrollo

## 2026-12-02 — Corrección de idioma regional: español latinoamericano

### Requisito aclarado
- El catálogo debe priorizar español latinoamericano, no español genérico ni castellano de España.
- La etiqueta `spa` solo identifica español y no demuestra variante latinoamericana.
- El usuario prefiere contenido en inglés antes que contenido de España cuando no hay opción latinoamericana.

### Investigación y decisión
- Los metadatos de Internet Archive pueden declarar idioma genérico sin variante regional.
- No se debe inferir variante por país de producción, título, sinopsis ni nacionalidad.
- Se adopta validación estricta: aceptar códigos regionales latinoamericanos explícitos (por ejemplo, `es-419`, `es-MX`, `es-AR`, `es-BO`) o etiquetas inequívocas; rechazar `spa`, `es`, `Spanish` y `es-ES` sin excepción.
- Los metadatos no verifican la pista de audio real. No se prometerá audio latino hasta inspeccionar las pistas del medio.

### Cambios aplicados
- `ExampleCatalogProvider.kt`: sustituido `isSpanish` por `isLatinAmericanSpanish`; se admiten únicamente códigos regionales latinoamericanos y etiquetas explícitas. Se introdujo `stringValues` para procesar campos como string o array sin unir idiomas distintos en una sola cadena.
- `searchUrl`: se quitó el filtro remoto `language:spa`, porque podría excluir registros que declaren códigos regionales. El filtrado regional estricto se aplica a cada resultado y vuelve a validarse al abrir la ficha.
- `docs/PROVIDERS.md`, `docs/ARCHITECTURE.md`, `README.md`: documentan política regional y límites de verificación de audio.
- `docs/CONTINUITY.md`: actualizado con estado exacto, CI #10 y trabajo pendiente.

### Estado de verificación
- CI #10 (run `46826221163`): éxito para commit `d09a4e3c63719924a999108b131ff43b24c4d613`; build y subida de artefacto confirmadas.
- El cambio regional se aplicó después de CI #10. Su compilación queda pendiente de la nueva ejecución de GitHub Actions.
- No se ha instalado el plugin ni probado la búsqueda dentro de CloudStream.
- No se ha verificado audio latino en archivos reales.
- No se implementó reproducción ni se extrajeron enlaces de vídeo.

## 2026-12-02 — CI #10 y dependencia HTTP

- CI #7 (run `46826069078`) falló porque `Requests` no estaba en el classpath de implementación.
- Se añadió `com.github.Blatzar:NiceHttp:0.4.11` como dependencia de implementación.
- Commit de dependencia: `d09a4e3c63719924a999108b131ff43b24c4d613`.
- CI #10 (run `46826221163`) terminó con `success`; los pasos de build, recolección y subida del artefacto terminaron correctamente.
- Artefacto `sylphra-latino-extensions`, ID `15576974691`, 10,719 bytes.
- No se descargó/inspeccionó el contenido del ZIP ni se probó instalación.

## 2026-12-02 — Integración inicial de catálogo Internet Archive

### Investigación
- Documentación CloudStream: proveedores implementan búsqueda, ficha y carga de enlaces; la API oficial `MainAPI` define `search(query)`, `load(url)` y `loadLinks(...)`.
- Internet Archive Advanced Search permite buscar elementos por metadatos.
- La Metadata API devuelve metadatos por identificador.
- Los metadatos de Internet Archive incluyen `language`, `licenseurl` y `mediatype`; el campo `language` puede ser genérico y no distingue necesariamente variantes regionales de audio.

### Cambios aplicados
- `ExampleCatalogProvider.kt`: proveedor de catálogo que consulta Advanced Search y filtra licencias CC0 1.0/Public Domain Mark; no implementa reproducción.
- `ExampleCatalogPlugin.kt`: mantiene registro del proveedor.
- `ExampleCatalog/build.gradle.kts`: versión de módulo incrementada a 2; metadatos de proveedor ajustados.
- `docs/PROVIDERS.md`, `README.md`, `docs/ARCHITECTURE.md`, `docs/CONTINUITY.md`: actualizados.

### Correcciones previas a CI
- Se verificó en el código oficial de CloudStream que `ExtractorLink` pertenece a `com.lagradost.cloudstream3.utils`; se corrigió la firma de callbacks. `SubtitleFile` se importa desde `com.lagradost.cloudstream3`.
- Se añadió lectura de campos JSON que pueden venir como string o array.
- CI #6 falló por falta del import `com.lagradost.cloudstream3.app`; se añadió.
- CI #7 falló por falta de NiceHttp; se añadió la dependencia indicada arriba.

## Estado funcional

- ExampleCatalog: búsqueda y ficha de Internet Archive con filtro regional estricto, pendiente de CI posterior a este cambio.
- No hay reproducción ni enlaces de vídeo.
- No hay proveedores de sitios externos de Film App implementados.
- Solo se implementarán integraciones con fuentes autorizadas, APIs oficiales o contenido público/propio.
