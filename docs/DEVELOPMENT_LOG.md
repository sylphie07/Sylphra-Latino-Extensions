# Registro de desarrollo

## 2026-12-02 — Corrección de idioma regional: español latinoamericano

### Requisito aclarado
- El catálogo debe priorizar español latinoamericano, no español genérico ni castellano de España.
- La etiqueta `spa` solo identifica español y no demuestra variante latinoamericana.
- El usuario prefiere contenido en inglés antes que contenido de España cuando no hay opción latinoamericana.

### Investigación y decisión
- Los metadatos de Internet Archive pueden declarar idioma genérico sin variante regional.
- No se debe inferir variante por país de producción, título, sinopsis ni nacionalidad.
- Se adopta validación estricta: aceptar códigos regionales latinoamericanos explícitos (por ejemplo, `es-419`, `es-MX`, `es-AR`, `es-BO`) o etiquetas inequívocas; rechazar `spa`, `es`, `Spanish` y `es-ES`.
- Se excluyó `es-GQ` porque Guinea Ecuatorial no pertenece a Latinoamérica.
- Los metadatos no verifican la pista de audio real. No se prometerá audio latino hasta inspeccionar las pistas del medio.

### Cambios aplicados
- `ExampleCatalogProvider.kt`: sustituido `isSpanish` por `isLatinAmericanSpanish`; se admiten únicamente códigos regionales latinoamericanos y etiquetas explícitas. Se introdujo `stringValues` para procesar campos como string o array sin unir idiomas distintos en una sola cadena.
- `searchUrl`: se quitó el filtro remoto `language:spa`, porque podría excluir registros que declaren códigos regionales. El filtrado regional estricto se aplica a cada resultado y vuelve a validarse al abrir la ficha.
- `docs/PROVIDERS.md`, `docs/ARCHITECTURE.md`, `README.md`: documentan política regional y límites de verificación de audio.
- CI #11 (run `46826884000`) compiló correctamente el primer filtro regional (commit `301d430cf70b4830896250f0792506ca829da46a`).
- Se retiró `es-GQ` de la lista de locales; este último ajuste requiere CI propia.

### Estado de verificación
- CI #10 (run `46826221163`): éxito para commit `d09a4e3c63719924a999108b131ff43b24c4d613`; artefacto subido.
- CI #11 (run `46826884000`): éxito para el filtro regional inicial.
- Último cambio de código (eliminación de `es-GQ`): pendiente de CI.
- No se ha instalado el plugin ni probado la búsqueda dentro de CloudStream.
- No se ha verificado audio latino en archivos reales.
- No se implementó reproducción ni se extrajeron enlaces de vídeo.

## 2026-12-02 — CI #10 y dependencia HTTP

- CI #7 (run `46826069078`) falló porque `Requests` no estaba en el classpath de implementación.
- Se añadió `com.github.Blatzar:NiceHttp:0.4.11` como dependencia de implementación.
- Commit de dependencia: `d09a4e3c63719924a999108b131ff43b24c4d613`.
- CI #10 (run `46826221163`) terminó con `success`; los pasos de build, recolección y subida del artefacto terminaron correctamente.
- Artefacto `sylphra-latino-extensions`, ID `15576974691`, 10,719 bytes.
- No se inspeccionó manualmente el ZIP ni se probó instalación.

## 2026-12-02 — Integración inicial de catálogo Internet Archive

- Se implementó búsqueda/ficha de películas de Internet Archive con licencias CC0/Public Domain Mark.
- Se corrigieron imports CloudStream y se añadió NiceHttp para el cliente HTTP.
- `loadLinks()` sigue devolviendo `false`; no se implementó reproducción.
- Solo se integrarán fuentes autorizadas, APIs oficiales o contenido público/propio.
