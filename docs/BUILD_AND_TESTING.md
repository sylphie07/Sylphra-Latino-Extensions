# Compilación y pruebas

## CI

El workflow .github/workflows/build.yml compila en GitHub Actions con JDK 17 y Gradle 8.12. Publica los archivos generados como artefacto de la ejecución; no hace push automático a ramas. Los cambios limitados a Markdown/documentación se excluyen de la ejecución automática.

Orden del workflow:

1. Ejecutar pruebas unitarias: gradle :ExampleCatalog:test --stacktrace.
2. Compilar plugins y metadata: gradle make makePluginsJson --stacktrace.
3. Recoger archivos .cs3 y plugins.json.
4. Subir el artefacto sylphra-latino-extensions.

## Compilación local

Con JDK 17 y Gradle configurados:

```bash
gradle :ExampleCatalog:test
gradle make makePluginsJson
```

## Estado de compilación y pruebas

- CI #17 (run 46831479807): success para el endurecimiento inicial del proveedor; artefacto ID 15581085183.
- CI #23 (run 46832930417): failure por escape de carácter inválido en CatalogPolicy.kt; corregido.
- CI #24 (run 46833154074): success; pruebas unitarias y build completados. Artefacto ID 15581240922.
- CI #25 (run 46833423959): las pruebas detectaron una ruta de licencia con segmentos de navegación que se normalizaba a una ruta permitida; fallo esperado de regresión.
- CI #26 (run 46833592567): success para commit 8e426af487918c4343ee8b0a325efe2ca1daa834. Pasaron las pruebas unitarias, compilación, recolección y subida del artefacto. Artefacto ID 15581138988.
- El ZIP de CI #26 fue descargado e inspeccionado: contiene ExampleCatalog.cs3 y plugins.json; el .cs3 contiene manifest.json y classes.dex. Manifiesto: com.sylphra.latino.ExampleCatalogPlugin, versión 2.

## Cobertura de pruebas

CatalogPolicyTest.kt contiene 9 pruebas unitarias que cubren:
- Códigos y etiquetas explícitas de español latinoamericano.
- Rechazo de español genérico, es-ES y es-GQ.
- Licencias Creative Commons canónicas y rechazo de hosts, protocolos, puertos, query, rutas adicionales y traversal.
- Validación de identificadores.
- Validación de URLs de detalle de archive.org.
- Escape de operadores Lucene.
- Normalización y límites de longitud de consultas.

## Verificación pendiente

- Instalación del .cs3 en CloudStream de prueba.
- Comprobación de que aparece el proveedor.
- Prueba de búsqueda y ficha con registros reales.
- Confirmación de variante regional en metadatos y, antes de anunciar audio latino, verificación de la pista real.
- No marcarlo como funcional hasta completar las pruebas aplicables.

## Limitaciones

La CI demuestra que las pruebas automatizadas, compilación y empaquetado pasaron. No prueba que el plugin se instale, que la API responda como se espera, que existan resultados regionales ni que los archivos tengan audio latino. Internet Archive prefiere códigos MARC21 en language, que suelen ser genéricos; el filtro regional estricto puede dar cero resultados. El fallback al inglés aún no está implementado: depende de un proveedor/reproductor futuro que pueda enumerar pistas.


## Corrección en curso — 2026-12-03

- Commit `0ac961b685bc948098a89c6d361d0fd05f2d8b5b`: se restauraron los helpers de filtro regional y escape Lucene en CatalogPolicy.kt, retirando solo la lógica de licencia.
- CI run `47185822012`: queued al registrar esta actualización; la corrección aún no está verificada por compilación ni pruebas.
