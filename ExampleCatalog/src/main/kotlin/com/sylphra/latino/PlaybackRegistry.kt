package com.sylphra.latino

import com.lagradost.cloudstream3.SubtitleFile
import com.lagradost.cloudstream3.mvvm.logError
import com.lagradost.cloudstream3.utils.ExtractorLink
import java.util.concurrent.CancellationException
import java.util.concurrent.CopyOnWriteArrayList

/** Dispatches requests to registered providers without coupling them to the catalog. */
internal object PlaybackRegistry {
    private val providers = CopyOnWriteArrayList<PlaybackProvider>()

    fun register(provider: PlaybackProvider) {
        if (provider.id.isBlank()) return
        if (providers.none { it.id == provider.id }) providers.add(provider)
    }

    suspend fun loadLinks(
        request: PlaybackRequest,
        isCasting: Boolean,
        subtitleCallback: (SubtitleFile) -> Unit,
        callback: (ExtractorLink) -> Unit
    ): Boolean {
        var emittedLink = false

        for (provider in providers) {
            try {
                provider.loadLinks(request, isCasting, subtitleCallback) { link ->
                    emittedLink = true
                    callback(link)
                }
                if (emittedLink) return true
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                // A failing provider must not prevent other registered providers from running.
                logError(e)
            }
        }

        return emittedLink
    }
}
