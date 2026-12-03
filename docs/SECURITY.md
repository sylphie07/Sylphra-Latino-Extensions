# Seguridad y cumplimiento

## Reglas del proyecto
- No ejecutar APKs de terceros como parte de la auditoría estática.
- No guardar claves API, cookies, credenciales ni tokens en Git.
- No desactivar TLS ni ignorar errores de certificados.
- No eludir DRM, autenticación, controles de acceso ni medidas anti-bot.
- No extraer ni redistribuir enlaces a obras protegidas sin autorización.
- Preferir APIs oficiales y fuentes con condiciones de uso claras.

## Credenciales TMDB
- Se solicita el API Read Access Token desde los ajustes del plugin.
- El token se almacena localmente en SharedPreferences del plugin.
- No se registra en logs ni se incorpora a los archivos del repositorio o al paquete .cs3.
- El usuario puede eliminarlo desde el mismo diálogo de configuración.

## Catálogo y reproducción
TMDB se usa para metadatos mediante su API oficial. La localización es-MX no certifica pistas de audio. El plugin no implementa reproducción ni obtiene enlaces de vídeo.

## Auditoría del APK Film App 5.0.6
El análisis inicial fue estático: listado ZIP y búsqueda de cadenas. No constituye auditoría de malware, análisis dinámico ni validación de los dominios encontrados.

SHA-256 del archivo analizado:
`8de6e1858acb49bb9437f750104021709050f2ae47d8b83e37fa1b971e8c908d`
