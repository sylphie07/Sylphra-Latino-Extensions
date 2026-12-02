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

    private val allowedLicenseFragments = listOf(
        "creativecommons.org/publicdomain/zero/1.0",
        "creativecommons.org/publicdomain/mark/1.0"
    )

    // ISO 639-1 + región: solo variantes latinoamericanas explícitas.
    private val latinAmericanSpanishLocales = setOf(
        "es-419", "es-ar", "es-bo", "es-cl", "es-co", "es-cr",
        "es-cu", "es-do", "es-ec", "es-sv", "es-gt", "es-hn",
        "es-mx", "es-ni", "es-pa", "es-py", "es-pe", "es-pr",
        "es-uy", "es-ve"
    )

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

    private fun isAllowedLicense(values: List<String>): Boolean {
        return values.any { raw ->
            val candidate = raw.trim()
            try {
                val uri = java.net.URI(candidate).normalize()
                val host = uri.host?.lowercase()
                val path = uri.path?.trimEnd('/')
                uri.scheme.equals("https", ignoreCase = true) &&
                    host == "creativecommons.org" &&
                    uri.userInfo == null &&
                    uri.port == -1 &&
                    uri.query == null &&
                    uri.fragment == null &&
                    allowedLicenseFragments.any { allowed ->
                        val allowedUri = java.net.URI(allowed)
                        path == allowedUri.path.trimEnd('/')
                    }
            } catch (_: Exception) {
                false
            }
        }
    }

    private fun isLatinAmericanSpanish(values: List<String>): Boolean {
        return values.any { raw ->
            val normalized = raw.trim().lowercase()
                .replace('_', '-')
                .replace(Regex("\\s+"), " ")

            normalized in latinAmericanSpanishLocales ||
                normalized in setOf(
                    "latin american spanish",
                    "spanish (latin america)",
                    "spanish - latin america",
                    "español latino",
                    "español latinoamericano",
                    "español de latinoamérica",
                    "espanol latino",
                    "espanol latinoamericano",
                    "espanol de latinoamerica"
                )
        }
    }

    private fun escapeLucenePhrase(value: String): String = buildString {
        value.trim().forEach { character ->
            if (character in "+-!(){}[]^\"~*?:\\/") append('\\')
            append(character)
        }
    }

    private fun searchUrl(query: String): String {
        val safeQuery = escapeLucenePhrase(query)
        if (safeQuery.isBlank()) return ""
        // No se filtra por language:spa: podría ocultar registros regionales.
        // La variante latinoamericana se valida después, con fail-closed.
        val lucene = "mediatype:movies AND " +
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
                    if (!isLatinAmericanSpanish(item.stringValues("language"))) continue
                    if (!isAllowedLicense(item.stringValues("licenseurl"))) continue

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
