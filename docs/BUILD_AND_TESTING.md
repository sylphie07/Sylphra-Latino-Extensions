# Compilación y pruebas

## CI

El workflow `.github/workflows/build.yml` compila en GitHub Actions con JDK 17 y Gradle 8.9. Publica los archivos generados como artefacto de la ejecución; no hace push automático a ramas.

## Compilación local

Con JDK 17, Android SDK y Gradle 8.9 instalados:

```bash
gradle make makePluginsJson
```

## Estado

La primera extensión `ExampleCatalog` es deliberadamente vacía. Sirve para validar registro y empaquetado, no ofrece películas, series ni enlaces.

## Verificación requerida

- Compilación completa de Gradle.
- Existencia del archivo `.cs3`.
- Instalación en CloudStream de prueba.
- Comprobación de que aparece el proveedor.
- No marcarlo como funcional hasta completar esas pruebas.
