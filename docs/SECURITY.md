# Seguridad y cumplimiento

## Reglas del proyecto

- No ejecutar APKs de terceros como parte de la auditoría estática.
- No guardar claves API, cookies, credenciales ni tokens en Git.
- No desactivar TLS ni ignorar errores de certificados.
- No eludir DRM, autenticación, controles de acceso ni medidas anti-bot.
- No extraer ni redistribuir enlaces a obras protegidas sin autorización.
- Preferir APIs oficiales y fuentes con condiciones de uso claras.

## Validación del proveedor Internet Archive

La búsqueda y las fichas conservan validaciones de seguridad para identificadores, URLs HTTPS canónicas y consultas Lucene. Se elimina la restricción de licencia como filtro de catálogo, pero esto no verifica derechos de autor ni concede permiso para redistribuir archivos. El proveedor sigue limitado a metadatos: `loadLinks()` devuelve false y no extrae enlaces de vídeo.

## Auditoría del APK Film App 5.0.6

El análisis inicial fue estático: listado ZIP y búsqueda de cadenas. No constituye auditoría de malware, análisis dinámico ni validación de los dominios encontrados.

SHA-256 del archivo analizado:
`8de6e1858acb49bb9437f750104021709050f2ae47d8b83e37fa1b971e8c908d`

No se registran aquí datos privados de configuración ni credenciales.
