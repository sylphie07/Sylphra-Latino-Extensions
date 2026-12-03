# Sylphra Latino Extensions

Repositorio privado para desarrollar una extensión de CloudStream centrada en un catálogo de películas y series con metadatos localizados en español latinoamericano.

## Estado actual
- Catálogo TMDB implementado para búsqueda de películas y series.
- Fichas de películas y series implementadas.
- Temporadas y episodios consultados desde TMDB.
- Metadatos solicitados en es-MX.
- El token de TMDB se configura en los ajustes del plugin y se guarda localmente.
- Internet Archive fue retirado.
- No hay reproducción de vídeo ni verificación de pistas de audio.

## Configuración
1. Crea una cuenta en https://www.themoviedb.org/.
2. Solicita el API Read Access Token desde https://www.themoviedb.org/settings/api.
3. Instala el plugin.
4. Abre los ajustes de Sylphra Latino y pega el token.
5. Guarda y prueba una búsqueda.

No compartas el token ni lo guardes en Git. TMDB es un catálogo de metadatos; el idioma es-MX localiza los textos, pero no garantiza doblaje latino.

## Preferencia de audio futura
Cuando una fuente de reproducción permita identificar pistas reales, el orden será español latinoamericano > inglés. El castellano de España no será sustituto automático.

## Alcance y seguridad
- Integraciones con APIs oficiales y fuentes autorizadas.
- Las referencias de dominios encontradas durante el análisis estático de Film App 5.0.6 son indicadores no verificados, no permiso para extraer o redistribuir contenido.
- El plugin actual solo consulta metadatos y no reproduce vídeo.

## Documentación
- Arquitectura: docs/ARCHITECTURE.md
- Compilación y pruebas: docs/BUILD_AND_TESTING.md
- Proveedores y referencias: docs/PROVIDERS.md
- Seguridad: docs/SECURITY.md
- Registro de desarrollo: docs/DEVELOPMENT_LOG.md
- Continuidad: docs/CONTINUITY.md
- Publicación: docs/PUBLISHING.md
