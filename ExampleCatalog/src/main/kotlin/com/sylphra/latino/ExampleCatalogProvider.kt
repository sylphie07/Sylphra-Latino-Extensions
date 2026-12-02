package com.sylphra.latino

import com.lagradost.cloudstream3.LoadResponse
import com.lagradost.cloudstream3.MainAPI
import com.lagradost.cloudstream3.SearchResponse
import com.lagradost.cloudstream3.TvType
import com.lagradost.cloudstream3.app
import com.lagradost.cloudstream3.SubtitleFile
import com.lagradost.cloudstream3.utils.ExtractorLink
import com.lagradost.cloudstream3.newMovieLoadResponse
import com.lagradost.cloudstream3.newMovieSearchResponse
import org.json.JSONArray
import org.json.JSONObject
import java.net.URLEncoder

/**
 * Catálogo de consulta de Internet Archive.
 *
 * Solo muestra películas con licencia CC0/Public Domain Mark y metadatos
 * explícitos de español latinoamericano. "spa" o "Spanish" sin región no
 * son suficientes. No extrae ni entrega enlaces de reproducción.
 */
class ExampleCatalogProvider : MainAPI() {
    override var mainUrl = "https://archive.org"
    override var name = "Sylphra Latino · Archivo Público"
    override var lang = "es"
    override val supportedTypes = setOf(TvType.Movie)
    override val hasMainPage = false

    private fun JSONObject.stringValues(key: String): List<String> {
        return when (val value = opt(key)) {
            is JSONArray -> (0 until value.length()).mapNotNull { index ->
                value.optString(index).takeIf { it.isNotBlank() }
            }
            is String -> value.split(Regex("[;,|\\n]"))
                .map(String::trim)
                .filter(String::isNotBlank)
            null -> emptyList()
            else -> listOf(value.toString()).filter(String::isNotBlank)
        }
    }

    private fun JSONObject.stringValue(key: String): String =
        stringValues(key).joinToString(" ").ifBlank { optString(key).takeIf { it != "null" }.orEmpty() }

    private fun searchUrl(query: String): String? =
        CatalogPolicy.buildSearchUrl(query, mainUrl)

    override suspend fun search(query: String): List<SearchResponse> {
        if (query.isBlank() || searchUrl(query) == null) return emptyList()

        return try {
            val response = app.get(searchUrl(query) ?: return emptyList()).text
            val docs = JSONObject(response)
                .optJSONObject("response")
                ?.optJSONArray("docs") ?: return emptyList()

            buildList {
                for (index in 0 until docs.length()) {
                    val item = docs.optJSONObject(index) ?: continue
                    val identifier = item.optString("identifier").takeIf(CatalogPolicy::isValidIdentifier) ?: continue
                    val title = item.optString("title").takeIf { it.isNotBlank() } ?: continue
                    if (!CatalogPolicy.isLatinAmericanSpanish(item.stringValues("language"))) continue
                    if (!CatalogPolicy.isAllowedLicense(item.stringValues("licenseurl"))) continue

                    add(
                        newMovieSearchResponse(
                            title,
                            "$mainUrl/details/$identifier",
                            TvType.Movie
                        ) {
                            this.posterUrl = "https://archive.org/services/img/$identifier"
                        }
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    override suspend fun load(url: String): LoadResponse? {
        val identifier = url.substringBefore('?').substringAfterLast('/').trim()
        if (identifier.length !in 1..80 || !identifier.matches(Regex("[A-Za-z0-9_-]+"))) return null

        return try {
            val metadata = JSONObject(app.get("$mainUrl/metadata/$identifier").text)
                .optJSONObject("metadata") ?: return null

            if (!isAllowedLicense(metadata.stringValues("licenseurl")) ||
                !isLatinAmericanSpanish(metadata.stringValues("language"))) return null

            val title = metadata.stringValue("title").takeIf { it.isNotBlank() } ?: identifier
            val description = metadata.stringValue("description").takeIf { it.isNotBlank() }
            val year = metadata.stringValue("year").toIntOrNull()
            val subjects = metadata.optJSONArray("subject")?.let { array ->
                (0 until array.length()).mapNotNull { array.optString(it).takeIf(String::isNotBlank) }
            } ?: emptyList()

            newMovieLoadResponse(
                title,
                "$mainUrl/details/$identifier",
                TvType.Movie,
                identifier
            ) {
                this.posterUrl = "https://archive.org/services/img/$identifier"
                this.plot = description
                this.year = year
                this.tags = subjects
            }
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun loadLinks(
        data: String,
        isCasting: Boolean,
        subtitleCallback: (SubtitleFile) -> Unit,
        callback: (ExtractorLink) -> Unit
    ): Boolean {
        // Catálogo de metadatos únicamente: no se distribuyen enlaces de vídeo.
        return false
    }
}
