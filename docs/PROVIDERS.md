# Proveedores y referencias investigadas

## ExampleCatalog — Internet Archive

Estado: implementación inicial de catálogo, correcciones de tipos, parseo e import del cliente HTTP aplicadas; CI #7 falló por dependencia NiceHttp ausente; se añadió NiceHttp 0.4.11 al classpath de implementación, commit d09a4e3c63719924a999108b131ff43b24c4d613. CI #8 pendiente, antes de prueba dentro de CloudStream.

- API de búsqueda oficial: `https://archive.org/advancedsearch.php`.
- API de metadatos oficial: `https://archive.org/metadata/{identifier}`.
- Consulta restringida a `mediatype:movies`, idioma `spa` y licencias Public Domain Mark 1.0 o CC0 1.0.
- La ficha vuelve a validar idioma y licencia antes de presentarse.
- No se extraen archivos, enlaces directos ni streams. `loadLinks()` devuelve `false`.
- El idioma `spa` acredita español, pero no permite distinguir español latino de castellano ni confirma una pista de audio concreta. Por tanto, esta integración no se presenta como catálogo exclusivamente latino.

La API de Internet Archive permite buscar metadatos y consultar la licencia declarada en el registro del elemento. La licencia es información declarada por quien subió el material; no constituye una garantía legal independiente sobre titularidad. Se mantiene la lista conservadora de CC0 y Public Domain Mark y se enlaza al registro original para que el usuario pueda revisar sus condiciones.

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
- Registrar documentación oficial, alcance de licencia, endpoints permitidos, idioma informado y pruebas reproducibles por cada proveedor.
