# Seguridad y cumplimiento

## Reglas del proyecto

- No ejecutar APKs de terceros como parte de la auditoría estática.
- No guardar claves API, cookies, credenciales ni tokens en Git.
- No desactivar TLS ni ignorar errores de certificados.
- No eludir DRM, autenticación, controles de acceso ni medidas anti-bot.
- No extraer ni redistribuir enlaces a obras protegidas sin autorización.
- Preferir APIs oficiales y fuentes con condiciones de uso claras.

## Validación del proveedor Internet Archive

La lógica de validación se encuentra en CatalogPolicy.kt y tiene pruebas unitarias:

- Solo identificadores de 1–80 caracteres alfanuméricos, guion o guion bajo.
- Solo URLs HTTPS del host archive.org con ruta exacta /details/{identifier}; no se aceptan credenciales, puertos, query, fragmentos ni hosts similares.
- Solo URI HTTPS de creativecommons.org con ruta raw exacta CC0 1.0 o Public Domain Mark 1.0; se rechazan credenciales, puertos, query, fragmentos, codificación alternativa y segmentos de navegación.
- Los términos de búsqueda se escapan para Lucene y se limitan a 120 caracteres.
- Las respuestas de búsqueda y las fichas se validan de nuevo por idioma regional y licencia.
- loadLinks() devuelve false: no se extraen ni entregan enlaces de vídeo.

## Auditoría del APK Film App 5.0.6

El análisis inicial fue estático: listado ZIP y búsqueda de cadenas. No constituye auditoría de malware, análisis dinámico ni validación de los dominios encontrados.

SHA-256 del archivo analizado:
`8de6e1858acb49bb9437f750104021709050f2ae47d8b83e37fa1b971e8c908d`

No se registran aquí datos privados de configuración ni credenciales.
