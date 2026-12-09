package com.sylphra.latino

import com.lagradost.cloudstream3.SubtitleFile
import com.lagradost.cloudstream3.utils.ExtractorLink

/**
 * Contract for a playback source whose integration and content access are authorized.
 * Implementations must report actual playable links through [callback].
 */
internal interface PlaybackProvider {
    val id: String

    suspend fun loadLinks(
        request: PlaybackRequest,
        isCasting: Boolean,
        subtitleCallback: (SubtitleFile) -> Unit,
        callback: (ExtractorLink) -> Unit
    )
}
