package com.sylphra.latino

import java.net.URLEncoder

internal object CatalogPolicy {
    const val API_BASE = "https://api.themoviedb.org/3"
    const val IMAGE_BASE = "https://image.tmdb.org/t/p/w500"
    const val METADATA_LANGUAGE = "es-MX"

    fun buildSearchUrl(query: String): String? {
        val normalized = query.trim().replace(Regex("\\s+"), " ")
        if (normalized.isBlank() || normalized.length > 120) return null
        return "$API_BASE/search/multi?query=${URLEncoder.encode(normalized, "UTF-8")}" +
            "&language=$METADATA_LANGUAGE&include_adult=false&page=1"
    }

    fun detailsUrl(mediaType: String, id: Int): String? {
        if (id <= 0 || mediaType !in setOf("movie", "tv")) return null
        return "$API_BASE/$mediaType/$id?language=$METADATA_LANGUAGE"
    }

    fun imageUrl(path: String?): String? =
        path?.takeIf { it.startsWith("/") && !it.contains("..") }?.let { "$IMAGE_BASE$it" }

    fun yearFromDate(date: String?): Int? =
        date?.take(4)?.toIntOrNull()
}
