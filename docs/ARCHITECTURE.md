# Arquitectura

## Objetivo
Extensión independiente de CloudStream para catálogo de películas y series con metadatos localizados en español latinoamericano. El proyecto no está afiliado a TMDB ni a Film App.

## Capas
1. **Catálogo y búsqueda:** API oficial TMDB.
2. **Metadatos:** títulos, sinopsis, imágenes, fechas y géneros.
3. **Episodios:** temporadas y episodios de series mediante endpoints oficiales TMDB.
4. **Preferencias de idioma:** metadatos solicitados en es-MX. Esto localiza textos y no demuestra idioma de doblaje ni pistas disponibles.
5. **Reproducción:** no implementada. loadLinks() devuelve false.

## TMDB
- API base: https://api.themoviedb.org/3.
- Búsqueda: /search/multi con include_adult=false y language=es-MX.
- Fichas: /movie/{id} y /tv/{id}.
- Episodios: /tv/{id}/season/{season_number}.
- Imágenes: https://image.tmdb.org/t/p/w500/.
- Autenticación: TMDB API Read Access Token en cabecera Bearer.
- El token se configura desde los ajustes del plugin y se guarda localmente en SharedPreferences. No se incluye en Git, en el artefacto ni en el código.
- TMDB proporciona metadatos, no enlaces de reproducción ni confirmación de pistas de audio.
- El parámetro es-MX no filtra ni certifica doblaje latinoamericano.

## Política de idioma
- Interfaz y metadatos solicitados en es-MX.
- No presentar el idioma de sinopsis/título como prueba de pista de audio.
- La prioridad de audio futuro será español latino > inglés. El castellano de España no será sustituto automático.
- Solo se podrá aplicar esta prioridad cuando una fuente de reproducción exponga las pistas reales.

## Seguridad y pruebas
- Los IDs TMDB deben ser enteros positivos.
- Las URL de detalle se validan contra host, ruta y locale esperados.
- Las rutas de imágenes solo aceptan paths relativos que comienzan por / y rechazan traversal.
- Consultas vacías o mayores de 120 caracteres se rechazan.
- CatalogPolicy.kt no depende de Android/CloudStream y tiene pruebas JUnit.
- GitHub Actions ejecuta :ExampleCatalog:test antes de compilar y empaquetar.

## Estado
- Internet Archive fue retirado del código y de la configuración del módulo.
- TMDB está implementado como catálogo de metadatos para películas y series.
- Requiere configurar el API Read Access Token en los ajustes del plugin.
- Reproducción y verificación de audio aún no implementadas.


## Fundación de reproducción (rama playback-foundation)
- `PlaybackDataParser` normaliza los formatos de datos ya emitidos por el catálogo TMDB.
- `PlaybackRequest` representa películas y episodios con metadatos opcionales.
- `PlaybackProvider` define el contrato para fuentes autorizadas.
- `PlaybackRegistry` coordina proveedores registrados y aísla sus fallos.
- No hay proveedores registrados por defecto: la arquitectura está preparada, pero no existe reproducción activa.
