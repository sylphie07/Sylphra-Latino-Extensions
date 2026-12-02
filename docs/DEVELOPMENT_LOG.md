# Registro de desarrollo

## 2026-12-02 — Preferencia de audio y validación regional final

### Requisito aclarado
- Prioridad de reproducción: español latinoamericano primero, inglés como segunda opción.
- No ofrecer castellano de España como sustituto automático; si solo existe esa pista, no seleccionar esa versión para esta preferencia.
- spa identifica español genérico y no demuestra variante latinoamericana.

### Cambios aplicados
- ExampleCatalogProvider.kt: filtro regional estricto, con códigos latinoamericanos explícitos y etiquetas inequívocas; excluye es-ES, es-GQ y valores genéricos sin región.
- Se retiró el filtro remoto language:spa; cada resultado se valida localmente y la ficha vuelve a comprobar idioma/licencia.
- README, arquitectura y proveedores describen la preferencia futura latino > inglés y los límites del proveedor actual.
- Documentación de continuidad, desarrollo y pruebas actualizada con estado real de CI y artefactos.

### Verificación
- CI #10 (run 46826221163): success. Artefacto ID 15576974691.
- CI #11 (run 46826884000): success. Artefacto ID 15577926934; ZIP inspeccionado y contiene ExampleCatalog.cs3 y plugins.json.
- CI #12 (run 46827126042): success para commit de código 8a3a129d343c8376ebee29b7cf1609503dfc2f22. Artefacto ID 15578505670; ZIP inspeccionado y contiene ExampleCatalog.cs3 y plugins.json; el .cs3 contiene manifest.json y classes.dex.
- CI verifica compilación/empaquetado, no instalación ni comportamiento en CloudStream.
- No se ha probado la búsqueda real ni se han verificado pistas de audio.

## 2026-12-02 — Dependencia HTTP y correcciones CI

- CI #7 falló porque Requests no estaba en el classpath de implementación.
- Se añadió com.github.Blatzar:NiceHttp:0.4.11.
- CI #10 terminó con success y artefacto subido.

## 2026-12-02 — Integración inicial de catálogo Internet Archive

- Se implementó búsqueda/ficha de películas de Internet Archive con licencias CC0/Public Domain Mark.
- Se corrigieron imports CloudStream y parseo de campos string/array.
- loadLinks() sigue devolviendo false; no se implementó reproducción.
- Solo se integrarán fuentes autorizadas, APIs oficiales o contenido público/propio.
