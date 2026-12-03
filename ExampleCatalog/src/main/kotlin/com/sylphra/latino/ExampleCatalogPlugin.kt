package com.sylphra.latino

import android.app.AlertDialog
import android.content.Context
import android.text.InputType
import android.widget.EditText
import com.lagradost.cloudstream3.plugins.CloudstreamPlugin
import com.lagradost.cloudstream3.plugins.Plugin

@CloudstreamPlugin
class ExampleCatalogPlugin : Plugin() {
    override fun load(context: Context) {
        val preferences = context.getSharedPreferences("sylphra_tmdb_settings", Context.MODE_PRIVATE)
        TmdbSettings.accessToken = preferences.getString("tmdb_read_access_token", null)

        openSettings = { settingsContext ->
            val input = EditText(settingsContext).apply {
                hint = "TMDB API Read Access Token"
                inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                setText(preferences.getString("tmdb_read_access_token", "").orEmpty())
                singleLine = true
            }

            AlertDialog.Builder(settingsContext)
                .setTitle("Configuración de Sylphra Latino")
                .setMessage("Pega tu TMDB API Read Access Token. Se guarda únicamente en este dispositivo.")
                .setView(input)
                .setNegativeButton("Cancelar", null)
                .setPositiveButton("Guardar") { _, _ ->
                    val token = input.text?.toString()?.trim().orEmpty()
                    preferences.edit().putString("tmdb_read_access_token", token).apply()
                    TmdbSettings.accessToken = token.takeIf { it.isNotBlank() }
                }
                .setNeutralButton("Eliminar clave") { _, _ ->
                    preferences.edit().remove("tmdb_read_access_token").apply()
                    TmdbSettings.accessToken = null
                }
                .show()
        }

        registerMainAPI(ExampleCatalogProvider())
    }
}
