# Sylphra Latino Extensions

Repositorio privado para desarrollar extensiones de CloudStream centradas en contenido en español latinoamericano.

## Estado actual

- Estructura Gradle multi-módulo y CI configuradas.
- CI #26 terminó correctamente: ejecutó pruebas unitarias, compiló y empaquetó el plugin.
- Ejecución: https://github.com/sylphie07/Sylphra-Latino-Extensions/actions/runs/46833592567.
- Artefacto CI #26: ID 15581138988. Inspeccionado: contiene ExampleCatalog.cs3 y plugins.json; el .cs3 contiene manifest.json y classes.dex.
- ExampleCatalog implementa búsqueda y fichas de películas de Internet Archive con licencias CC0/Public Domain Mark y metadatos regionales explícitos de español latinoamericano.
- La política de validación está separada en CatalogPolicy.kt y cubierta por pruebas JUnit.
- Se validan códigos regionales, licencias canónicas, identificadores, URLs de detalle y consultas Lucene.
- No hay reproducción de vídeo implementada ni pruebas de instalación/búsqueda dentro de CloudStream.

## Preferencia de idioma

Orden deseado para reproducción cuando una fuente exponga pistas verificables:

1. Español latinoamericano.
2. Inglés.
3. No ofrecer castellano de España como sustituto automático.

Si una película solo tiene audio en castellano de España y no hay pista latina ni inglesa, debe quedar como no disponible para esta preferencia. Los metadatos de idioma no prueban por sí solos que exista una pista de audio: cualquier promesa de audio deberá basarse en la verificación de la pista real.

Internet Archive recomienda códigos MARC21 en el campo language, que suelen identificar el idioma sin región. El filtro estricto puede dejar el catálogo sin resultados; no se relajará mediante suposiciones.

## Alcance y seguridad

- Arquitectura modular con separación de catálogo, metadatos, episodios y reproducción.
- Integraciones únicamente con servicios y contenidos cuya utilización esté autorizada.
- Las referencias de dominios encontradas durante el análisis estático de Film App 5.0.6 se documentan como indicadores no verificados. Su presencia en un APK no acredita actividad, relación contractual ni permiso para extraer o redistribuir contenido.
- Compilación y pruebas reproducibles mediante GitHub Actions.

## Documentación

- Arquitectura: docs/ARCHITECTURE.md
- Compilación y pruebas: docs/BUILD_AND_TESTING.md
- Proveedores y referencias: docs/PROVIDERS.md
- Seguridad: docs/SECURITY.md
- Registro de desarrollo: docs/DEVELOPMENT_LOG.md
- Continuidad: docs/CONTINUITY.md

## Distribución en CloudStream

La distribución pública se mantendrá separada del código fuente privado. Consulta [docs/PUBLISHING.md](docs/PUBLISHING.md) para el manifiesto, las URLs previstas y los pasos de publicación. El repositorio público aún debe crearse; no se debe introducir la URL HTML del repositorio privado en CloudStream.
