# Sylphra Latino Extensions

Repositorio privado para desarrollar extensiones de CloudStream centradas en contenido en español latinoamericano.

## Estado actual

- Estructura Gradle multi-módulo y CI configuradas.
- CI #10, #11 y #12 terminaron correctamente.
- CI #12 compiló el filtro regional final y subió el artefacto sylphra-latino-extensions: https://github.com/sylphie07/Sylphra-Latino-Extensions/actions/runs/46827126042.
- El artefacto #12 fue inspeccionado: contiene ExampleCatalog.cs3 y plugins.json; el .cs3 incluye manifest.json y classes.dex.
- ExampleCatalog implementa búsqueda y fichas de películas de Internet Archive con licencia CC0/Public Domain Mark y metadatos regionales explícitos de español latinoamericano.
- El filtro no considera spa o «Spanish» genérico como español latino; tampoco acepta es-ES ni variantes fuera de Latinoamérica.
- No hay reproducción de vídeo implementada ni pruebas de instalación/búsqueda dentro de CloudStream.

## Preferencia de idioma

Orden deseado para reproducción cuando una fuente exponga pistas verificables:

1. Español latinoamericano.
2. Inglés.
3. No ofrecer castellano de España como sustituto automático.

Si una película solo tiene audio en castellano de España y no hay pista latina ni inglesa, debe quedar como no disponible para esta preferencia. Los metadatos de idioma no prueban por sí solos que exista una pista de audio: cualquier promesa de audio deberá basarse en la verificación de la pista real.

El proveedor actual de Internet Archive solo cataloga registros con variante latinoamericana declarada; el fallback al inglés queda como política para futuras fuentes/reproductores que puedan enumerar y verificar pistas de audio.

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
