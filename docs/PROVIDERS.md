# Proveedores y referencias investigadas

## ExampleCatalog — Internet Archive

Estado: búsqueda y fichas implementadas para películas con licencia CC0 1.0/Public Domain Mark 1.0 y metadatos regionales explícitos de español latinoamericano. CI #26 confirmó pruebas unitarias, compilación y empaquetado; la instalación y búsqueda dentro de CloudStream siguen pendientes.

- API oficial de búsqueda: https://archive.org/advancedsearch.php.
- API oficial de metadatos: https://archive.org/metadata/{identifier}.
- La búsqueda obtiene candidatos por tipo de medio y licencia; el proveedor valida después el idioma regional declarado.
- Se aceptan códigos regionales latinoamericanos explícitos (por ejemplo, es-419, es-MX, es-AR, es-BO) y etiquetas inequívocas como «Latin American Spanish» o «español latinoamericano».
- Se rechazan spa, es, Spanish y «castellano» cuando aparecen sin una región/variante latinoamericana explícita. No se acepta es-ES ni es-GQ.
- La ficha vuelve a validar idioma y licencia antes de presentarse.
- La licencia se valida como URI HTTPS de creativecommons.org, sin credenciales, puerto, query ni fragmento, con ruta raw exacta CC0 1.0 o Public Domain Mark 1.0. Las rutas con segmentos de navegación o codificación alternativa no se aceptan.
- El identificador se limita a 1–80 caracteres alfanuméricos, guion o guion bajo.
- La URL de detalle debe ser HTTPS en archive.org y seguir el patrón exacto /details/{identifier}.
- Los términos de búsqueda escapan operadores y caracteres especiales Lucene; consultas vacías o de más de 120 caracteres se rechazan.
- No se extraen archivos, enlaces directos ni streams. loadLinks() devuelve false.

**Límite importante del idioma:** la documentación de Internet Archive dice que el campo language es el idioma principal del material y que se prefieren códigos MARC21. Estos suelen ser códigos genéricos (por ejemplo, spa) y no incluyen región. Por tanto, la política regional estricta puede excluir muchos registros e incluso dejar el catálogo sin resultados. No se relaja el filtro para aumentar artificialmente los resultados.

**Límite de verificación:** los metadatos regionales son declaraciones del registro/uploader; no demuestran por sí solos que el archivo tenga una pista de audio latino. La integración actual es solo catálogo/metadata, no un reproductor ni un verificador de pistas de audio. Si la variante no está declarada de forma inequívoca, el contenido se excluye para evitar etiquetarlo incorrectamente como latino.

**Preferencia global de reproducción:** español latinoamericano primero; inglés como segunda opción; el castellano de España no se ofrece como sustituto automático. Esta prioridad solo se podrá aplicar en proveedores futuros que permitan identificar las pistas reales. El catálogo actual de Internet Archive no implementa fallback de audio inglés.

La licencia es información declarada por quien subió el material; no constituye una garantía legal independiente sobre titularidad. Se mantiene la lista conservadora de CC0 y Public Domain Mark y se enlaza al registro original para que el usuario pueda revisar sus condiciones.

## Referencias estáticas de Film App 5.0.6

Las referencias siguientes se extrajeron estáticamente del APK. No se ha observado tráfico de red ni confirmado que estén activas o que la aplicación las utilice.

| Dominio | Clasificación provisional | Estado |
|---|---|---|
| image.tmdb.org | Imágenes/metadatos | Referencia estática; uso y condiciones por verificar |
| allpeliculas.mx | Posible fuente externa | No verificada |
| pelishouse.com | Posible fuente externa | No verificada |
| repelis.red | Posible fuente externa | No verificada |
| cinetux.nu | Posible fuente externa | No verificada |
| pelispedia.mobi | Posible fuente externa | No verificada |
| pelisxd.com | Posible fuente externa | No verificada |
| rexpelis.com | Posible fuente externa | No verificada |
| pelisplay.co | Posible fuente externa | No verificada |
| waaw.tv | Posible reproductor externo | No verificada |
| dooood.com | Posible reproductor externo | No verificada |

## Reglas

- La presencia de un dominio no prueba que sea fuente de catálogo, endpoint vigente o permiso de uso.
- No se desarrollarán extractores para contenido protegido sin autorización del proveedor o titular.
- Se podrán implementar conectores para APIs oficiales, contenido de dominio público, bibliotecas propias y servicios con permiso explícito.
- Registrar documentación oficial, alcance de licencia, endpoints permitidos, variante regional declarada y pruebas reproducibles por cada proveedor.
