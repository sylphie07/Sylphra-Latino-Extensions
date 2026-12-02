# Publicación para CloudStream

## Separación de repositorios

- Desarrollo privado: `sylphie07/Sylphra-Latino-Extensions`.
- Distribución pública prevista: `sylphie07/Sylphra-Latino-Extensions-Repo`.
- El repositorio privado conserva el código fuente, pruebas, documentación interna y CI.
- El repositorio público contendrá exclusivamente los archivos de distribución: manifiesto del repositorio, `plugins.json`, archivos `.cs3` y README de instalación.

## URLs previstas

Una vez creado el repositorio público y subidos los archivos:

- Manifiesto para añadir en CloudStream:
  `https://raw.githubusercontent.com/sylphie07/Sylphra-Latino-Extensions-Repo/main/repo.json`
- Índice de plugins:
  `https://raw.githubusercontent.com/sylphie07/Sylphra-Latino-Extensions-Repo/main/plugins.json`
- Archivo del plugin: URL pública HTTPS del `.cs3` publicada en el índice.

No usar la página HTML del repositorio ni la URL de la rama como dirección de instalación.

## Manifiesto inicial

```json
{
  "name": "Sylphra Latino",
  "description": "Extensiones de catálogo en español latinoamericano para CloudStream",
  "manifestVersion": 1,
  "pluginLists": [
    "https://raw.githubusercontent.com/sylphie07/Sylphra-Latino-Extensions-Repo/main/plugins.json"
  ]
}
```

## Requisitos antes de publicar

1. Crear manualmente el repositorio público vacío `Sylphra-Latino-Extensions-Repo` bajo la cuenta sylphie07. La integración GitHub disponible en esta sesión no expone una acción para crear repositorios, por lo que no se puede completar ese paso desde aquí.
2. Una vez creado, comprobar que es público y que su rama predeterminada es `main`.
3. Publicar `repo.json`, `plugins.json`, los `.cs3` generados y un README con instrucciones.
4. Configurar publicación automatizada desde el repositorio privado mediante un secreto de acceso limitado con permiso de escritura al repositorio público, o realizar la primera publicación manual.
5. Confirmar que las URLs raw devuelven JSON/CS3 y no una página HTML.
6. Añadir la URL raw de `repo.json` en CloudStream y comprobar que aparece la extensión.

## Estado actual

- El proyecto privado compila y empaqueta correctamente en CI #26.
- El artefacto de CI #26 fue inspeccionado; incluye `ExampleCatalog.cs3` y `plugins.json`.
- El archivo generado actualmente no se considera publicable todavía: el repositorio privado no es accesible anónimamente y no se ha validado la instalación en CloudStream.
- La extensión actual solo ofrece búsqueda y fichas de películas de Internet Archive con licencia CC0/Public Domain Mark y metadatos regionales explícitos; no reproduce vídeo.
- La creación del repositorio público es el único bloqueo externo inmediato para preparar el destino real de distribución.
