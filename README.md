# Sylphra Latino Extensions

Repositorio privado para desarrollar extensiones de CloudStream centradas en contenido en español latinoamericano.

## Estado actual

- Estructura Gradle multi-módulo y CI configuradas.
- CI #10 compiló correctamente y subió el artefacto `sylphra-latino-extensions`: https://github.com/sylphie07/Sylphra-Latino-Extensions/actions/runs/46826221163.
- ExampleCatalog implementa búsqueda y fichas de películas de Internet Archive con licencia CC0/Public Domain Mark y metadatos regionales explícitos de español latinoamericano.
- El filtro ya no considera `spa` o «Spanish» genérico como español latino; tampoco acepta `es-ES`.
- No hay reproducción de vídeo implementada ni pruebas de instalación/búsqueda dentro de CloudStream.

## Criterio de idioma

La prioridad es español latinoamericano. Solo se aceptan variantes regionales declaradas de forma explícita (por ejemplo, `es-419`, `es-MX`, `es-AR`, `es-BO`). El español genérico no basta. Los metadatos regionales tampoco prueban por sí solos que exista una pista de audio latino: cualquier promesa de audio deberá basarse en la verificación de la pista real.

## Alcance y seguridad

- Arquitectura modular con separación de catálogo, metadatos, temporadas, episodios y reproducción.
- Integraciones únicamente con servicios y contenidos cuya utilización esté autorizada.
- Las referencias de dominios encontradas durante el análisis estático de Film App 5.0.6 se documentan como indicadores no verificados. Su presencia en un APK no acredita actividad, relación contractual ni permiso para extraer o redistribuir contenido.
- Compilación reproducible mediante GitHub Actions.

## Documentación

- Arquitectura: docs/ARCHITECTURE.md
- Compilación y pruebas: docs/BUILD_AND_TESTING.md
- Proveedores y referencias: docs/PROVIDERS.md
- Seguridad: docs/SECURITY.md
- Registro de desarrollo: docs/DEVELOPMENT_LOG.md
- Continuidad: docs/CONTINUITY.md
