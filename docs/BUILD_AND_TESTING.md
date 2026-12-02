# Compilación y pruebas

## CI

El workflow .github/workflows/build.yml compila en GitHub Actions con JDK 17 y Gradle. Publica los archivos generados como artefacto de la ejecución; no hace push automático a ramas. Los cambios limitados a Markdown/documentación se excluyen de la ejecución automática.

## Compilación local

Con JDK 17 y Gradle configurados, ejecutar:

```bash
gradle make makePluginsJson
```

## Estado de compilación

- CI #10 (run 46826221163): success; artefacto ID 15576974691.
- CI #11 (run 46826884000): success; artefacto ID 15577926934.
- CI #12 (run 46827126042): success para el filtro regional; artefacto ID 15578505670.
- CI #13–#15: canceladas durante la secuencia de endurecimiento del proveedor.
- CI #16 (run 46831345917): failure por un literal de carácter Kotlin con escape no válido; corregido en commit bd056a4f5859adaec232141c8a5a4a9906cecac9.
- CI #17 (run 46831479807): success para commit bd056a4f5859adaec232141c8a5a4a9906cecac9; artefacto ID 15581085183.
- El ZIP de CI #17 fue inspeccionado: incluye ExampleCatalog.cs3 y plugins.json; el .cs3 contiene manifest.json y classes.dex. Manifiesto: com.sylphra.latino.ExampleCatalogPlugin, versión 2.

## Verificación requerida

- Compilación completa de Gradle: verificada para CI #10–#12 y CI #17.
- Existencia del .cs3 y estructura ZIP: verificada para CI #11, #12 y #17.
- Instalación en CloudStream de prueba: pendiente.
- Comprobación de que aparece el proveedor: pendiente.
- Prueba de búsqueda y ficha con registros reales: pendiente.
- Confirmación de variante regional en metadatos y, antes de anunciar audio latino, verificación de la pista real: pendiente.
- No marcarlo como funcional hasta completar las pruebas aplicables.

## Limitaciones

La CI solo demuestra compilación y empaquetado; no prueba que el plugin se instale, que la API responda como se espera, que existan resultados regionales ni que los archivos tengan audio latino. Internet Archive prefiere códigos MARC21 en language, que suelen ser genéricos; el filtro regional estricto puede dar cero resultados. El fallback al inglés aún no está implementado: depende de un proveedor/reproductor futuro que pueda enumerar pistas.
