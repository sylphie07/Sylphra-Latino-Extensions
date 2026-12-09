package com.sylphra.latino

/** Normalized metadata needed by an authorized playback integration. */
internal data class PlaybackRequest(
    val tmdbId: Int,
    val type: PlaybackType,
    val title: String? = null,
    val year: Int? = null,
    val season: Int? = null,
    val episode: Int? = null,
    val tmdbEpisodeId: Int? = null,
    val imdbId: String? = null
)

internal enum class PlaybackType {
    MOVIE,
    TV_EPISODE
}
