# Proveedores y referencias

## TMDB — proveedor único de catálogo

Estado: implementado en el módulo ExampleCatalog; compilación y prueba CI pendientes.

- Documentación oficial: https://developer.themoviedb.org/docs.
- Autenticación: API Read Access Token enviado como Bearer.
- Búsqueda combinada: /3/search/multi.
- Películas: /3/movie/{id}.
- Series: /3/tv/{id}.
- Temporadas/episodios: /3/tv/{id}/season/{season_number}.
- Localización de metadatos: es-MX.
- Imágenes: image.tmdb.org/t/p/w500.
- Adultos excluidos en búsqueda.
- La credencial se configura desde los ajustes del plugin, se guarda localmente y nunca se escribe en el repositorio.

### Límite de idioma
TMDB localiza los campos de texto, pero no certifica que exista doblaje latino ni identifica necesariamente las pistas de audio disponibles. No se debe mostrar una insignia "Audio latino" basándose en es-MX, el idioma original, la nacionalidad de producción o la sinopsis.

### Límite de reproducción
Este proveedor solo entrega catálogo y metadatos. loadLinks() devuelve false. No se extraen ni redistribuyen streams.

## Fuentes investigadas en Film App 5.0.6

Las siguientes referencias se extrajeron estáticamente del APK. No se ha observado tráfico de red ni confirmado que estén activas o que la aplicación las utilice. Su presencia en el APK no acredita autorización para reutilizar catálogos, enlaces o reproductores.

| Dominio | Clasificación provisional | Estado |
|---|---|---|
| image.tmdb.org | Imágenes | Dominio asociado a imágenes TMDB; usar API oficial y respetar sus condiciones |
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

No se implementarán extractores de contenido protegido sin autorización verificable. Se podrán integrar fuentes oficiales, servicios propios o proveedores que autoricen expresamente la integración.

## Proveedor retirado

Internet Archive fue eliminado del código activo porque su campo language suele identificar el idioma de forma genérica y no permite aplicar con fiabilidad la preferencia regional del proyecto. No quedan endpoints ni validadores de archive.org en el proveedor activo.


## Contrato de reproducción (rama playback-foundation)
La capa `PlaybackProvider` y el `PlaybackRegistry` permiten integrar proveedores independientes sin acoplarlos al catálogo TMDB. Cada proveedor deberá contar con autorización verificable y emitir enlaces reales mediante el callback de CloudStream. No se ha registrado ningún proveedor concreto; el registro permanece vacío y no se generan enlaces. La presencia de este contrato no acredita disponibilidad de reproducción.
