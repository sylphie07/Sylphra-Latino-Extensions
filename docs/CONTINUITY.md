# Continuidad del proyecto

## Objetivo

Desarrollar extensiones independientes de CloudStream, priorizando contenido en español latinoamericano. El proyecto es independiente de Film App y mantiene documentación técnica persistente.

## Rama y estado al 2026-12-02

- Rama autorizada: main.
- Último commit de código: bd056a4f5859adaec232141c8a5a4a9906cecac9 (corrección del literal Kotlin en el escape Lucene; incluye endurecimiento de búsqueda, licencias e identificadores).
- Los commits posteriores a ese SHA actualizan únicamente documentación: README, arquitectura, proveedores, pruebas, registro y continuidad.
- CI #10 (run 46826221163): éxito; artefacto ID 15576974691.
- CI #11 (run 46826884000): éxito; artefacto ID 15577926934.
- CI #12 (run 46827126042): éxito para el filtro regional final; artefacto ID 15578505670.
- CI #13–#15: canceladas durante la secuencia de correcciones consecutivas.
- CI #16 (run 46831345917): falló por un literal de carácter Kotlin con escape no válido en la función de Lucene; corregido en commit bd056a4f5859adaec232141c8a5a4a9906cecac9.
- CI #17 (run 46831479807): pendiente para verificar la corrección.
- No se ha probado instalación ni búsqueda dentro de CloudStream.
- No existe reproducción de vídeo.

## Decisiones

- Cada proveedor se mantendrá aislado.
- Catálogo, metadatos, episodios y reproducción serán capas diferenciadas.
- La prioridad es español latinoamericano, no español genérico ni castellano de España.
- Orden de reproducción futuro: español latinoamericano > inglés > no ofrecer castellano de España como sustituto automático.
- Solo se acepta una variante latinoamericana cuando los metadatos declaran una región/código inequívoco (por ejemplo, es-419, es-MX, es-AR, es-BO) o una etiqueta explícita equivalente.
- spa, es, Spanish o «castellano» sin región no prueban variante latinoamericana; es-ES se excluye.
- Internet Archive prefiere códigos MARC21 en language; el filtro regional estricto puede producir pocos o ningún resultado. No se relajará con inferencias.
- País de producción o país de origen no prueba idioma de doblaje. Metadatos regionales tampoco prueban una pista de audio real.
- Las referencias del APK Film App 5.0.6 son inventario de investigación, no prueba de endpoints operativos ni permiso de uso.
- Solo se integrarán fuentes autorizadas, APIs oficiales, contenido público con derechos verificables o servicios propios.
- No se afirmará que una extensión funciona hasta compilarla y probarla en CloudStream.

## Cambios aplicados

- Estructura Gradle multi-módulo y CI.
- ExampleCatalog implementa búsqueda y fichas de películas de Internet Archive, limitadas a licencias CC0 1.0/Public Domain Mark 1.0.
- Filtro de español latinoamericano regional explícito; excluye español genérico y castellano de España.
- Consultas Lucene escapadas y espacios normalizados.
- Identificadores validados antes de consultar Metadata API.
- Licencias validadas por URI HTTPS canónica, host y ruta exactos.
- Se mantiene validación de licencia e idioma tanto en búsqueda como en ficha.
- No se implementa reproducción: loadLinks() devuelve false.
- Documentación de arquitectura, proveedores, seguridad, pruebas, desarrollo y continuidad actualizada.

## Historial de CI

- CI #1: fallo por accessor implementation.
- CI #2: fallo por metadata Kotlin; se actualizó Kotlin Gradle Plugin a 2.3.0 y Gradle CI a 8.12.
- CI #3 (run 46824573814): éxito para el scaffold previo.
- CI #6 (run 46825717722): fallo por import faltante com.lagradost.cloudstream3.app; corregido.
- CI #7 (run 46826069078): fallo por falta de NiceHttp; corregido añadiendo com.github.Blatzar:NiceHttp:0.4.11.
- CI #10 (run 46826221163): éxito.
- CI #11 (run 46826884000): éxito.
- CI #12 (run 46827126042): éxito.
- CI #13–#15: canceladas por commits consecutivos.
- CI #16 (run 46831345917): fallo de compilación por escape de carácter Kotlin; corregido.
- CI #17 (run 46831479807): pendiente.

## Próximos pasos

1. Confirmar CI #16 y corregir cualquier error de compilación.
2. Añadir pruebas de comportamiento para filtros regionales, licencias e identificadores.
3. Instalar el .cs3 en CloudStream y verificar que aparece el proveedor.
4. Probar búsqueda/ficha con registros reales de Internet Archive; el campo language puede no contener región.
5. Evaluar fuentes autorizadas que expongan variante regional y pistas de audio verificables.
6. Implementar selección de audio latino > inglés solo cuando las pistas puedan identificarse.
7. No añadir reproducción ni extractores de sitios no autorizados.

## Restricciones conocidas

La integración actual es solo catálogo/metadata. Los registros y licencias son declaraciones de Internet Archive/uploader y requieren revisión de cada elemento. La lista de dominios de Film App sigue sin estar verificada. El filtro regional depende de metadatos explícitos y puede producir pocos o ningún resultado.
