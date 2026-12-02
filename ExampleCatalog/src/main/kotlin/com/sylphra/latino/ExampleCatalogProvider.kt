package com.sylphra.latino

import com.lagradost.cloudstream3.LoadResponse
import com.lagradost.cloudstream3.MainAPI
import com.lagradost.cloudstream3.SearchResponse
import com.lagradost.cloudstream3.TvType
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
 * Solo muestra películas cuyo metadato declara Public Domain Mark 1.0
 * o CC0 1.0 y cuyo idioma primario está marcado como español (spa).
 * No extrae ni entrega enlaces de reproducción.
 */
class ExampleCatalogProvider : MainAPI() {
    override var mainUrl = "https://archive.org"
    override var name = "Sylphra Latino · Archivo Público"
    override var lang = "es"
    override val supportedTypes = setOf(TvType.Movie)
    override val hasMainPage = false

    private val allowedLicenseFragments = listOf(
        "creativecommons.org/publicdomain/zero/1.0",
        "creativecommons.org/publicdomain/mark/1.0"
    )

    private fun JSONObject.stringValue(key: String): String {
        return when (val value = opt(key)) {
            is JSONArray -> (0 until value.length()).joinToString(" ") { value.optString(it) }
            is String -> value
            else -> value?.toString().orEmpty()
        }
    }

    private fun isAllowedLicense(value: String): Boolean {
        val normalized = value.lowercase()
        return allowedLicenseFragments.any(normalized::contains)
    }

    private fun isSpanish(value: String): Boolean {
        val normalized = value.lowercase().trim()
        return normalized == "spa" || normalized == "es" ||
            normalized.startsWith("es-") || normalized == "spanish" ||
            normalized == "castellano"
    }

    private fun searchUrl(query: String): String {
        val safeQuery = query.replace("\\", " ").replace("\"", " ").trim()
        val lucene = "mediatype:movies AND language:spa AND " +
            "(licenseurl:*publicdomain/zero/1.0* OR licenseurl:*publicdomain/mark/1.0*) " +
            "AND title:\"$safeQuery\""
        val encoded = URLEncoder.encode(lucene, "UTF-8")
        return "$mainUrl/advancedsearch.php?q=$encoded" +
            "&fl[]=identifier&fl[]=title&fl[]=year&fl[]=language&fl[]=licenseurl&fl[]=description" +
            "&rows=50&page=1&output=json"
    }

    override suspend fun search(query: String): List<SearchResponse> {
        if (query.isBlank()) return emptyList()

        return try {
            val response = app.get(searchUrl(query)).text
            val docs = JSONObject(response)
                .optJSONObject("response")
                ?.optJSONArray("docs") ?: return emptyList()

            buildList {
                for (index in 0 until docs.length()) {
                    val item = docs.optJSONObject(index) ?: continue
                    val identifier = item.optString("identifier").takeIf { it.isNotBlank() } ?: continue
                    val title = item.optString("title").takeIf { it.isNotBlank() } ?: continue
                    val language = item.stringValue("language")
                    val license = item.stringValue("licenseurl")
                    if (!isSpanish(language) || !isAllowedLicense(license)) continue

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
        if (identifier.isBlank() || identifier.contains("..")) return null

        return try {
            val metadata = JSONObject(app.get("$mainUrl/metadata/$identifier").text)
                .optJSONObject("metadata") ?: return null

            val license = metadata.stringValue("licenseurl")
            val language = metadata.stringValue("language")
            if (!isAllowedLicense(license) || !isSpanish(language)) return null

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
        subtitleCallback: (com.lagradost.cloudstream3.SubtitleFile) -> Unit,
        callback: (com.lagradost.cloudstream3.ExtractorLink) -> Unit
    ): Boolean {
        // Catálogo de metadatos únicamente: no se distribuyen enlaces de vídeo.
        return false
    }
}
