# Sylphra Latino Extensions

Repositorio privado para desarrollar extensiones de CloudStream con preferencia por contenido en español latino.

## Estado actual

- Estructura Gradle multi-módulo creada a partir de la plantilla de CloudStream.
- Módulo `ExampleCatalog`: plugin de demostración registrado y compilado correctamente por GitHub Actions.
- CI #3 completada con éxito: [ver ejecución](https://github.com/sylphie07/Sylphra-Latino-Extensions/actions/runs/46824573814).
- El workflow confirmó la generación de al menos un archivo `.cs3` y subió el artefacto `sylphra-latino-extensions`.
- La instalación en CloudStream todavía no está verificada.
- No hay proveedores de películas/series funcionales implementados.

## Alcance

- Arquitectura modular compatible con CloudStream.
- Separación de catálogo, metadatos, temporadas, episodios y reproducción.
- Preferencia por audio español latino, sin inferir idioma únicamente por el título.
- Integraciones únicamente con servicios y contenidos cuya utilización esté autorizada.
- Compilación reproducible mediante GitHub Actions.

Las referencias de dominios encontradas durante el análisis estático de Film App 5.0.6 se documentan como indicadores no verificados. Su presencia en un APK no acredita actividad, relación contractual ni permiso para extraer o redistribuir contenido.

## Documentación

- [Arquitectura](docs/ARCHITECTURE.md)
- [Compilación y pruebas](docs/BUILD_AND_TESTING.md)
- [Proveedores y referencias](docs/PROVIDERS.md)
- [Seguridad](docs/SECURITY.md)
- [Registro de desarrollo](docs/DEVELOPMENT_LOG.md)
- [Continuidad](docs/CONTINUITY.md)
