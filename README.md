# Sylphra Latino Extensions

Repositorio privado para desarrollar extensiones de CloudStream con preferencia por contenido en español latino.

## Estado actual

- Estructura Gradle multi-módulo y CI configuradas.
- CI #3 compiló el scaffold y subió un artefacto .cs3: https://github.com/sylphie07/Sylphra-Latino-Extensions/actions/runs/46824573814.
- ExampleCatalog tiene una integración inicial de búsqueda y fichas de películas de Internet Archive con licencia CC0/Public Domain Mark e idioma declarado español.
- CI #6 falló por un import faltante del cliente HTTP; corregido en el commit 7d2aa9f4dc69a8bc71947529e2c7b7d00422b988. CI #7 pendiente: https://github.com/sylphie07/Sylphra-Latino-Extensions/actions/runs/46826069078.
- La integración nueva aún no tiene compilación confirmada ni prueba dentro de CloudStream.
- No hay reproducción de vídeo implementada.

## Alcance

- Arquitectura modular compatible con CloudStream.
- Separación de catálogo, metadatos, temporadas, episodios y reproducción.
- Preferencia por español latino solo cuando una fuente informa variante o pista de audio verificable. El metadato spa de Internet Archive solo acredita español genérico.
- Integraciones únicamente con servicios y contenidos cuya utilización esté autorizada.
- Compilación reproducible mediante GitHub Actions.

Las referencias de dominios encontradas durante el análisis estático de Film App 5.0.6 se documentan como indicadores no verificados. Su presencia en un APK no acredita actividad, relación contractual ni permiso para extraer o redistribuir contenido.

## Documentación

- Arquitectura: docs/ARCHITECTURE.md
- Compilación y pruebas: docs/BUILD_AND_TESTING.md
- Proveedores y referencias: docs/PROVIDERS.md
- Seguridad: docs/SECURITY.md
- Registro de desarrollo: docs/DEVELOPMENT_LOG.md
- Continuidad: docs/CONTINUITY.md
