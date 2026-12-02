# Registro de desarrollo

## 2026-12-02 — Endurecimiento del catálogo y validación regional

### Investigación
- La documentación oficial de Internet Archive define language como idioma principal del material y prefiere códigos MARC21. Estos códigos suelen ser genéricos, por lo que no prueban la variante latinoamericana.
- Se mantiene la política estricta; no se infiere la región por país de producción ni por título.
- Referencias consultadas: documentación de metadatos IA y documentación de Advanced Search API.

### Cambios aplicados
- ExampleCatalogProvider.kt: los términos de búsqueda ahora escapan operadores y caracteres especiales de Lucene y normalizan espacios de control.
- ExampleCatalogProvider.kt: el identificador antes de consultar Metadata API se limita a caracteres alfanuméricos, guion y guion bajo, máximo 80 caracteres.
- ExampleCatalogProvider.kt: la licencia ahora exige URI HTTPS de creativecommons.org, sin credenciales, puerto, query ni fragmento y con ruta exacta CC0 1.0 o Public Domain Mark 1.0.
- README.md, docs/ARCHITECTURE.md y docs/PROVIDERS.md actualizados con el endurecimiento y la limitación de idioma MARC21.
- Se mantiene loadLinks() = false: el proveedor sigue siendo solo catálogo/metadata.

### Verificación
- CI #12 (run 46827126042): success para la implementación regional anterior.
- CI #13–#15: ejecuciones canceladas durante la secuencia de correcciones consecutivas.
- CI #16 (run 46831345917): falló por un literal de carácter Kotlin con secuencia de escape no válida en la función de escape Lucene (línea 103). Se corrigió el literal para representar una sola barra invertida.
- CI #17 (run 46831479807): success para commit bd056a4f5859adaec232141c8a5a4a9906cecac9. Artefacto ID 15581085183 descargado e inspeccionado: ExampleCatalog.cs3 y plugins.json; dentro del .cs3 están manifest.json y classes.dex.
- No se ha probado instalación en CloudStream, búsqueda real ni pistas de audio.
- No se ha implementado reproducción ni fallback de audio inglés.

## 2026-12-02 — Dependencia HTTP y correcciones CI

- CI #7 falló porque Requests no estaba en el classpath de implementación.
- Se añadió com.github.Blatzar:NiceHttp:0.4.11.
- CI #10 terminó con success y artefacto subido.

## 2026-12-02 — Integración inicial de catálogo Internet Archive

- Se implementó búsqueda/ficha de películas de Internet Archive con licencias CC0/Public Domain Mark.
- Se corrigieron imports CloudStream y parseo de campos string/array.
- loadLinks() sigue devolviendo false; no se implementó reproducción.
- Solo se integrarán fuentes autorizadas, APIs oficiales o contenido público/propio.
