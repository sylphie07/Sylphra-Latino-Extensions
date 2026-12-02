# Continuidad del proyecto

## Estado actual — 2026-12-02

Repositorio: sylphie07/Sylphra-Latino-Extensions  
Visibilidad: privado  
Rama autorizada: main  
HEAD antes de esta continuación: f28b7b9104a3f16284d6cc4dd9313ad8906e01bf

## Objetivo

Crear un repositorio modular de extensiones CloudStream, con preferencia por español latino, separado de Film App y con documentación técnica persistente.

## Decisiones

- Cada proveedor se mantendrá aislado.
- Catálogo, metadatos, episodios y reproducción serán capas diferenciadas.
- Las referencias del APK Film App 5.0.6 son inventario de investigación, no prueba de endpoints operativos ni permiso de uso.
- Solo se integrarán fuentes autorizadas, APIs oficiales, contenido público con derechos verificables o servicios propios.
- No se afirmará que una extensión funciona hasta compilarla y probarla en CloudStream.

## Cambios aplicados

- Estructura Gradle multi-módulo y workflow de CI.
- CI #3 exitosa: compiló el módulo y subió el artefacto `sylphra-latino-extensions` (ID 15576287681).
- Kotlin Gradle Plugin 2.3.0 y Gradle 8.12.
- ExampleCatalog reemplazado por un catálogo inicial de Internet Archive: búsqueda de películas con idioma declarado español y licencia CC0 1.0 o Public Domain Mark 1.0; consulta de metadatos y validación de licencia en ficha.
- No se implementa reproducción: `loadLinks()` devuelve false.
- La documentación distingue español genérico de audio latino; el campo de idioma de Internet Archive no prueba variante latinoamericana ni pista de audio.

## Estado de validación

- CI #1: fallo por accessor implementation.
- CI #2: fallo por Kotlin metadata.
- CI #3: éxito para el scaffold previo (run 46824573814); no incluye la integración de Internet Archive recién aplicada.
- La integración Internet Archive está aplicada; se corrigió la firma de callbacks para usar ExtractorLink desde el paquete utils y se hizo tolerante el parseo de campos repetibles. CI para f28b7b9 falló por falta del import com.lagradost.cloudstream3.app. Se añadió el import correcto, commit 7d2aa9f4dc69a8bc71947529e2c7b7d00422b988; CI #7 (run 46826069078) falló porque el stub de CloudStream usa NiceHttp Requests, que no estaba en el classpath de implementación. Se añadió NiceHttp 0.4.11 al classpath de implementación en el commit d09a4e3c63719924a999108b131ff43b24c4d613; CI #8 pendiente.
- No se ha probado instalación ni funcionamiento dentro de CloudStream.

## Próximos pasos

1. Revisar CI #8 tras añadir NiceHttp y corregir cualquier error restante.
2. Corregir errores de compilación reales.
3. Probar búsqueda y ficha; confirmar manejo de campos reales del API.
4. Confirmar plugin en CloudStream.
5. No añadir reproducción sin verificar derechos y autorización de cada archivo.

## Restricciones conocidas

La integración es solo catálogo/metadata. Los registros y licencias son declaraciones de Internet Archive/uploader y requieren revisión de cada elemento. La lista de dominios de Film App sigue sin ser verificada.
