package com.sylphra.latino

import java.net.URI
import java.net.URLEncoder

/**
 * Pure validation and query-building rules. Kept free of Android/CloudStream
 * dependencies so the security-sensitive behavior can be unit-tested.
 */
internal object CatalogPolicy {
    private val allowedLicensePaths = setOf(
        "/publicdomain/zero/1.0",
        "/publicdomain/mark/1.0"
    )

    private val latinAmericanSpanishLocales = setOf(
        "es-419", "es-ar", "es-bo", "es-cl", "es-co", "es-cr",
        "es-cu", "es-do", "es-ec", "es-sv", "es-gt", "es-hn",
        "es-mx", "es-ni", "es-pa", "es-py", "es-pe", "es-pr",
        "es-uy", "es-ve"
    )

    private val explicitLatinAmericanSpanishLabels = setOf(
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

    private val identifierPattern = Regex("[A-Za-z0-9_-]{1,80}")
    private const val MAX_QUERY_LENGTH = 120

    fun isValidIdentifier(identifier: String): Boolean =
        identifierPattern.matches(identifier)

    fun identifierFromDetailsUrl(rawUrl: String): String? {
        return try {
            val uri = URI(rawUrl)
            if (!uri.scheme.equals("https", ignoreCase = true) ||
                !uri.host.equals("archive.org", ignoreCase = true) ||
                uri.userInfo != null || uri.port != -1 ||
                uri.query != null || uri.fragment != null) return null

            val match = Regex("^/details/([A-Za-z0-9_-]{1,80})/?$").matchEntire(uri.path ?: "")
            match?.groupValues?.get(1)
        } catch (_: Exception) {
            null
        }
    }

    fun isAllowedLicense(values: List<String>): Boolean =
        values.any { raw ->
            try {
                val uri = URI(raw.trim()).normalize()
                uri.scheme.equals("https", ignoreCase = true) &&
                    uri.host.equals("creativecommons.org", ignoreCase = true) &&
                    uri.userInfo == null &&
                    uri.port == -1 &&
                    uri.query == null &&
                    uri.fragment == null &&
                    uri.path?.trimEnd('/') in allowedLicensePaths
            } catch (_: Exception) {
                false
            }
        }

    fun isLatinAmericanSpanish(values: List<String>): Boolean =
        values.any { raw ->
            val normalized = raw.trim().lowercase()
                .replace('_', '-')
                .replace(Regex("\\s+"), " ")
            normalized in latinAmericanSpanishLocales ||
                normalized in explicitLatinAmericanSpanishLabels
        }

    fun escapeLucenePhrase(value: String): String = buildString {
        value.trim().replace(Regex("\\s+"), " ").forEach { character ->
            if (character in "+-!(){}[]^\"~*?:\\\\/&|") append('\\\\')
            append(character)
        }
    }

    fun buildSearchUrl(query: String, baseUrl: String): String? {
        val normalized = query.trim().replace(Regex("\\s+"), " ")
        if (normalized.isBlank() || normalized.length > MAX_QUERY_LENGTH) return null

        val safeQuery = escapeLucenePhrase(normalized)
        val lucene = "mediatype:movies AND " +
            "(licenseurl:*publicdomain/zero/1.0* OR licenseurl:*publicdomain/mark/1.0*) " +
            "AND title:\"$safeQuery\""
        val encoded = URLEncoder.encode(lucene, "UTF-8")
        return "${baseUrl.trimEnd('/')}/advancedsearch.php?q=$encoded" +
            "&fl[]=identifier&fl[]=title&fl[]=year&fl[]=language&fl[]=licenseurl&fl[]=description" +
            "&rows=50&page=1&output=json"
    }
}
