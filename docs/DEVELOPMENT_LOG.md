# Registro de desarrollo

## 2026-12-02 — Endurecimiento del catálogo y validación regional

### Investigación
- La documentación oficial de Internet Archive define language como idioma principal del material y prefiere códigos MARC21. Estos códigos suelen ser genéricos, por lo que no prueban la variante latinoamericana.
- Se mantiene la política estricta; no se infiere la región por país de producción ni por título.
- Referencias consultadas: documentación de metadatos IA y documentación de Advanced Search API.

### Cambios aplicados
- ExampleCatalogProvider.kt: los términos de búsqueda ahora escapan operadores y caracteres especiales de Lucene y normalizan espacios de control.
- ExampleCatalogProvider.kt: el identificador antes de consultar Metadata API se limita a caracteres alfanuméricos, guion y guion bajo, máximo 80 caracteres.
- ExampleCatalogProvider.kt: la licencia ahora exige URI HTTPS de creativecommons.org, sin userinfo/puerto/query/fragmento y con ruta exacta CC0 1.0 o Public Domain Mark 1.0. Esto evita aceptar coincidencias de texto dentro de URLs ajenas.
- README.md, docs/ARCHITECTURE.md y docs/PROVIDERS.md actualizados con el endurecimiento y la limitación de idioma MARC21.
- Se mantiene loadLinks() = false: el proveedor sigue siendo solo catálogo/metadata.

### Estado de verificación
- CI #12 (run 46827126042): éxito para la implementación regional anterior.
- CI #13–#15: ejecuciones canceladas al encadenar correcciones antes de terminar la compilación.
- CI #16 (run 46831345917): en ejecución para el último cambio de código, commit a066378167b0d3055a71164ed4d16e213c71477b. En el momento de este registro, Gradle estaba configurándose; el paso de compilación aún no había comenzado.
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
