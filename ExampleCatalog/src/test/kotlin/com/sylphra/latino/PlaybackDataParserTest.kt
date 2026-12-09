package com.sylphra.latino

import org.junit.Assert.*
import org.junit.Test

class PlaybackDataParserTest {
    @Test fun parsesExistingMovieDetailUrl() {
        val request = PlaybackDataParser.parse(
            "https://api.themoviedb.org/3/movie/603?language=es-MX"
        )

        assertNotNull(request)
        assertEquals(603, request?.tmdbId)
        assertEquals(PlaybackType.MOVIE, request?.type)
        assertNull(request?.season)
        assertNull(request?.episode)
    }

    @Test fun parsesExistingEpisodeDataFormat() {
        val request = PlaybackDataParser.parse("1399|2|3|987654")

        assertNotNull(request)
        assertEquals(1399, request?.tmdbId)
        assertEquals(PlaybackType.TV_EPISODE, request?.type)
        assertEquals(2, request?.season)
        assertEquals(3, request?.episode)
        assertEquals(987654, request?.tmdbEpisodeId)
    }

    @Test fun acceptsEpisodeWithoutTmdbEpisodeId() {
        val request = PlaybackDataParser.parse("1399|0|1|-1")

        assertNotNull(request)
        assertNull(request?.tmdbEpisodeId)
    }

    @Test fun rejectsMalformedOrUnsafeData() {
        assertNull(PlaybackDataParser.parse(""))
        assertNull(PlaybackDataParser.parse("0|1|1|10"))
        assertNull(PlaybackDataParser.parse("1399|-1|1|10"))
        assertNull(PlaybackDataParser.parse("1399|1|0|10"))
        assertNull(PlaybackDataParser.parse("1399|1|1|10|extra"))
        assertNull(PlaybackDataParser.parse("https://evil.example/3/movie/603?language=es-MX"))
        assertNull(PlaybackDataParser.parse("https://api.themoviedb.org/3/movie/0?language=es-MX"))
    }
}
