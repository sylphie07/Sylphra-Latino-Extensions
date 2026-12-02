# Arquitectura

## Objetivo

Desarrollar extensiones independientes de CloudStream con arquitectura modular, priorizando metadatos y contenido en español latino.

## Capas

1. **Catálogo:** descubrimiento, búsqueda y fichas.
2. **Metadatos:** títulos, identificadores, sinopsis, imágenes, fechas y puntuaciones.
3. **Episodios:** temporadas, episodios y orden.
4. **Reproducción:** integración con fuentes autorizadas y compatibles con CloudStream.
5. **Preferencias de idioma:** priorizar audio latino cuando la fuente proporcione información fiable.

## Principios

- No acoplar metadatos a un proveedor de vídeo.
- Cada proveedor debe poder habilitarse o deshabilitarse de forma independiente.
- No considerar una URL estática del APK como proveedor activo.
- No incluir credenciales, tokens ni cookies privadas en el repositorio.
- Registrar evidencia y pruebas antes de marcar una integración como funcional.

## Estado verificado

- La estructura Gradle compila en GitHub Actions.
- El módulo ExampleCatalog registra un plugin CloudStream y un MainAPI vacío.
- El workflow confirma que se generó al menos un `.cs3` y subió un artefacto.
- La instalación en CloudStream, la búsqueda y la reproducción aún no están probadas.
- CI #6 de la integración falló por un import faltante del cliente HTTP; se corrigió importando com.lagradost.cloudstream3.app. CI #7 está pendiente.
- No hay todavía un proveedor externo de catálogo funcional.

## Próxima implementación

Validar primero la compatibilidad del plugin en CloudStream y elegir una API pública con condiciones de uso compatibles. Mantener la reproducción fuera del alcance hasta confirmar derechos y enlaces directos permitidos.
