package com.sylphra.latino

import com.lagradost.cloudstream3.*
import com.lagradost.cloudstream3.app
import com.lagradost.cloudstream3.mvvm.logError
import com.lagradost.cloudstream3.utils.ExtractorLink
import org.json.JSONObject

/**
 * TMDB metadata catalog. It does not provide video streams or certify audio tracks.
 * The es-MX parameter localizes metadata; it is not proof of Latin American dubbing.
 */
class ExampleCatalogProvider : MainAPI() {
    override var mainUrl = CatalogPolicy.API_BASE
    override var name = "Sylphra Latino · TMDB"
    override var lang = "es-MX"
    override val supportedTypes = setOf(TvType.Movie, TvType.TvSeries)
    override val hasMainPage = false

    private fun authHeaders(): Map<String, String> {
        val token = TmdbSettings.accessToken.orEmpty()
        return mapOf(
            "Authorization" to "Bearer $token",
            "accept" to "application/json"
        )
    }

    override suspend fun search(query: String): List<SearchResponse> {
        val url = CatalogPolicy.buildSearchUrl(query) ?: return emptyList()
        if (TmdbSettings.accessToken.isNullOrBlank()) return emptyList()

        return try {
            val results = JSONObject(app.get(url, headers = authHeaders()).text)
                .optJSONArray("results") ?: return emptyList()

            buildList {
                for (i in 0 until results.length()) {
                    val item = results.optJSONObject(i) ?: continue
                    val mediaType = item.optString("media_type")
                    val id = item.optInt("id", -1)
                    if (id <= 0) continue

                    val title = when (mediaType) {
                        "movie" -> item.optString("title")
                        "tv" -> item.optString("name")
                        else -> continue
                    }.takeIf { it.isNotBlank() } ?: continue
                    val detailsUrl = CatalogPolicy.detailsUrl(mediaType, id) ?: continue
                    val poster = CatalogPolicy.imageUrl(item.optString("poster_path").takeIf { it != "null" })

                    when (mediaType) {
                        "movie" -> add(newMovieSearchResponse(title, detailsUrl, TvType.Movie) {
                            this.posterUrl = poster
                        })
                        "tv" -> add(newTvSeriesSearchResponse(title, detailsUrl, TvType.TvSeries) {
                            this.posterUrl = poster
                        })
                    }
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    override suspend fun load(url: String): LoadResponse? {
        if (TmdbSettings.accessToken.isNullOrBlank()) return null
        val match = Regex("^https://api\\.themoviedb\\.org/3/(movie|tv)/([1-9][0-9]*)\\?language=es-MX$").matchEntire(url)
            ?: return null
        val mediaType = match.groupValues[1]
        val id = match.groupValues[2].toIntOrNull() ?: return null

        return try {
            val details = JSONObject(app.get(url, headers = authHeaders()).text)
            val title = if (mediaType == "movie") details.optString("title") else details.optString("name")
            if (title.isBlank()) return null
            val overview = details.optString("overview").takeIf { it.isNotBlank() && it != "null" }
            val poster = CatalogPolicy.imageUrl(details.optString("poster_path").takeIf { it != "null" })
            val backdrop = CatalogPolicy.imageUrl(details.optString("backdrop_path").takeIf { it != "null" })
            val releaseDate = if (mediaType == "movie") details.optString("release_date") else details.optString("first_air_date")
            val year = CatalogPolicy.yearFromDate(releaseDate)
            val genres = details.optJSONArray("genres")?.let { array ->
                (0 until array.length()).mapNotNull { array.optJSONObject(it)?.optString("name")?.takeIf(String::isNotBlank) }
            }

            if (mediaType == "movie") {
                newMovieLoadResponse(title, url, TvType.Movie, url) {
                    this.posterUrl = poster
                    this.backgroundPosterUrl = backdrop
                    this.plot = overview
                    this.year = year
                    this.tags = genres
                }
            } else {
                val episodes = mutableListOf<Episode>()
                val seasons = details.optJSONArray("seasons")
                if (seasons != null) {
                    for (seasonIndex in 0 until seasons.length()) {
                        val season = seasons.optJSONObject(seasonIndex) ?: continue
                        val seasonNumber = season.optInt("season_number", -1)
                        if (seasonNumber < 0) continue
                        val seasonUrl = "${CatalogPolicy.API_BASE}/tv/$id/season/$seasonNumber?language=${CatalogPolicy.METADATA_LANGUAGE}"
                        val seasonData = JSONObject(app.get(seasonUrl, headers = authHeaders()).text)
                        val seasonEpisodes = seasonData.optJSONArray("episodes") ?: continue
                        for (episodeIndex in 0 until seasonEpisodes.length()) {
                            val episode = seasonEpisodes.optJSONObject(episodeIndex) ?: continue
                            val episodeNumber = episode.optInt("episode_number", -1)
                            if (episodeNumber < 0) continue
                            val episodeId = episode.optInt("id", -1)
                            val episodeName = episode.optString("name").takeIf { it.isNotBlank() }
                                ?: "Episodio $episodeNumber"
                            val episodeData = "$id|$seasonNumber|$episodeNumber|$episodeId"
                            episodes.add(newEpisode(episodeData) {
                                this.name = episodeName
                                this.season = seasonNumber
                                this.episode = episodeNumber
                                this.posterUrl = CatalogPolicy.imageUrl(episode.optString("still_path").takeIf { it != "null" })
                                this.description = episode.optString("overview").takeIf { it.isNotBlank() && it != "null" }
                            })
                        }
                    }
                }

                newTvSeriesLoadResponse(title, url, TvType.TvSeries, episodes) {
                    this.posterUrl = poster
                    this.backgroundPosterUrl = backdrop
                    this.plot = overview
                    this.year = year
                    this.tags = genres
                }
            }
        } catch (e: Exception) {
            // Preserve the actual HTTP/JSON failure in CloudStream logs instead of
            // silently converting every TMDB error into a generic null response.
            logError(e)
            throw ErrorLoadingException("TMDB detail request failed: ${e.message ?: e::class.simpleName}")
        }
    }

    override suspend fun loadLinks(
        data: String,
        isCasting: Boolean,
        subtitleCallback: (SubtitleFile) -> Unit,
        callback: (ExtractorLink) -> Unit
    ): Boolean {
        val request = PlaybackDataParser.parse(data) ?: return false
        return PlaybackRegistry.loadLinks(request, isCasting, subtitleCallback, callback)
    }
}
