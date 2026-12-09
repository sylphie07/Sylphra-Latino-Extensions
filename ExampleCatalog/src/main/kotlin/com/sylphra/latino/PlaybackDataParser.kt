package com.sylphra.latino

/** Converts the existing CloudStream loadLinks data formats into a typed request. */
internal object PlaybackDataParser {
    private val movieUrl = Regex(
        "^https://api\\.themoviedb\\.org/3/movie/([1-9][0-9]*)\\?language=es-MX$"
    )

    fun parse(data: String): PlaybackRequest? {
        val movieMatch = movieUrl.matchEntire(data)
        if (movieMatch != null) {
            val tmdbId = movieMatch.groupValues[1].toIntOrNull() ?: return null
            return PlaybackRequest(tmdbId = tmdbId, type = PlaybackType.MOVIE)
        }

        val parts = data.split('|')
        if (parts.size != 4) return null

        val tmdbId = parts[0].toIntOrNull()?.takeIf { it > 0 } ?: return null
        val season = parts[1].toIntOrNull()?.takeIf { it >= 0 } ?: return null
        val episode = parts[2].toIntOrNull()?.takeIf { it > 0 } ?: return null
        val episodeId = parts[3].toIntOrNull()?.takeIf { it > 0 }

        return PlaybackRequest(
            tmdbId = tmdbId,
            type = PlaybackType.TV_EPISODE,
            season = season,
            episode = episode,
            tmdbEpisodeId = episodeId
        )
    }
}
