# Compilación y pruebas

## CI

El workflow `.github/workflows/build.yml` compila en GitHub Actions con JDK 17 y Gradle. Publica los archivos generados como artefacto de la ejecución; no hace push automático a ramas.

## Compilación local

Con JDK 17 y Gradle configurados:

```bash
gradle make makePluginsJson
```

## Estado de compilación

- CI #10 (run `46826221163`) terminó con éxito para el commit `d09a4e3c63719924a999108b131ff43b24c4d613`; artefacto ID `15576974691`.
- CI #11 (run `46826884000`) terminó con éxito para el filtro regional inicial, commit `301d430cf70b4830896250f0792506ca829da46a`.
- La exclusión adicional de `es-GQ` se aplicó después de CI #11 y requiere una ejecución nueva.

## Verificación requerida

- Compilación completa de Gradle.
- Existencia del archivo `.cs3` en el artefacto y compatibilidad con CloudStream.
- Instalación en CloudStream de prueba.
- Comprobación de que aparece el proveedor.
- Prueba de búsqueda y ficha con registros reales.
- Confirmación de variante regional en metadatos y, antes de anunciar audio latino, verificación de la pista real.
- No marcarlo como funcional hasta completar las pruebas aplicables.

## Limitaciones

La CI solo demuestra compilación y empaquetado; no prueba que el plugin se instale, que la API responda como se espera, que existan resultados regionales ni que los archivos tengan audio latino.
