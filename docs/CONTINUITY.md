# Continuidad del proyecto

## Objetivo

Desarrollar extensiones independientes de CloudStream, priorizando contenido en español latinoamericano. El proyecto es independiente de Film App y mantiene documentación técnica persistente.

## Rama y estado al 2026-12-02

- Rama autorizada: main.
- Último HEAD observado antes de esta actualización de continuidad: e31072396469411bffe683c8c6da28071a7303fa (solo documentación posterior al código verificado por CI #12). El commit de esta actualización será el nuevo HEAD de main.
- CI #10 (run 46826221163): éxito para la dependencia NiceHttp; artefacto ID 15576974691.
- CI #11 (run 46826884000): éxito para el filtro regional inicial; artefacto ID 15577926934.
- CI #12 (run 46827126042): éxito para el código regional final del commit 8a3a129d343c8376ebee29b7cf1609503dfc2f22; artefacto ID 15578505670.
- El ZIP de CI #12 fue descargado e inspeccionado: contiene ExampleCatalog.cs3 y plugins.json. El archivo .cs3 contiene manifest.json y classes.dex; manifiesto: com.sylphra.latino.ExampleCatalogPlugin, versión 2.
- El filtro regional excluye es-GQ (Guinea Ecuatorial), es-ES, y cualquier idioma sin región latinoamericana explícita.
- No se ha probado instalación ni búsqueda dentro de CloudStream.
- No existe reproducción de vídeo.

## Decisiones

- Cada proveedor se mantendrá aislado.
- Catálogo, metadatos, episodios y reproducción serán capas diferenciadas.
- La prioridad es español latinoamericano, no español genérico ni castellano de España.
- Orden de reproducción futuro: español latinoamericano > inglés > no ofrecer castellano de España como sustituto automático.
- Solo se acepta una variante latinoamericana cuando los metadatos declaran una región/código inequívoco (por ejemplo, es-419, es-MX, es-AR, es-BO) o una etiqueta explícita equivalente.
- spa, es, Spanish o «castellano» sin región no prueban variante latinoamericana; es-ES se excluye.
- País de producción o país de origen no prueba idioma de doblaje. Metadatos regionales tampoco prueban una pista de audio real.
- Las referencias del APK Film App 5.0.6 son inventario de investigación, no prueba de endpoints operativos ni permiso de uso.
- Solo se integrarán fuentes autorizadas, APIs oficiales, contenido público con derechos verificables o servicios propios.
- No se afirmará que una extensión funciona hasta compilarla y probarla en CloudStream.

## Cambios aplicados

- Estructura Gradle multi-módulo y CI.
- ExampleCatalog implementa búsqueda y fichas de películas de Internet Archive, limitadas a licencias CC0 1.0/Public Domain Mark 1.0.
- Se sustituyó el filtro de español genérico por una lista regional explícita de variantes latinoamericanas; el filtro falla de forma cerrada cuando la región no está declarada.
- Se retiró el filtro remoto language:spa para no descartar de antemano posibles registros regionales; la validación local estricta sigue siendo obligatoria.
- Se mantiene la validación de licencia tanto en búsqueda como en ficha.
- No se implementa reproducción: loadLinks() devuelve false.
- README, arquitectura, proveedores, pruebas, desarrollo y continuidad documentan el criterio regional, el fallback futuro a inglés y sus límites.

## Historial de CI

- CI #1: fallo por accessor implementation.
- CI #2: fallo por metadata Kotlin; se actualizó Kotlin Gradle Plugin a 2.3.0 y Gradle CI a 8.12.
- CI #3 (run 46824573814): éxito para el scaffold previo.
- CI #6 (run 46825717722): fallo por import faltante com.lagradost.cloudstream3.app; corregido.
- CI #7 (run 46826069078): fallo por falta de NiceHttp; corregido añadiendo com.github.Blatzar:NiceHttp:0.4.11.
- CI #10 (run 46826221163): éxito; artefacto inspeccionado.
- CI #11 (run 46826884000): éxito; artefacto inspeccionado.
- CI #12 (run 46827126042): éxito; artefacto inspeccionado, incluye el filtro regional final.

## Próximos pasos

1. Instalar el .cs3 en CloudStream y verificar que aparece el proveedor.
2. Probar búsqueda/ficha con registros reales de Internet Archive y comprobar si sus metadatos contienen códigos regionales.
3. Evaluar fuentes autorizadas que expongan variante regional y pistas de audio verificables.
4. Implementar selección de audio latino > inglés solo cuando las pistas puedan identificarse.
5. No añadir reproducción ni extractores de sitios no autorizados.

## Restricciones conocidas

La integración actual es solo catálogo/metadata. Los registros y licencias son declaraciones de Internet Archive/uploader y requieren revisión de cada elemento. La lista de dominios de Film App sigue sin estar verificada. El filtro regional depende de metadatos explícitos: puede producir pocos o ningún resultado cuando los registros solo declaran spa.
