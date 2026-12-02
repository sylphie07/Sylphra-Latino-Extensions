# Arquitectura

## Objetivo

Desarrollar extensiones independientes de CloudStream con arquitectura modular, priorizando metadatos y contenido en español latino.

## Capas propuestas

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

## Estado

Diseño propuesto. Ningún módulo de proveedor está implementado todavía.
