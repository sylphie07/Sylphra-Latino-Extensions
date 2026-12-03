package com.sylphra.latino

import org.junit.Assert.*
import org.junit.Test

class CatalogPolicyTest {
    @Test fun buildsLocalizedMultiSearchUrl() {
        val url = CatalogPolicy.buildSearchUrl("  blue   movie  ")!!
        assertTrue(url.startsWith("https://api.themoviedb.org/3/search/multi?"))
        assertTrue(url.contains("language=es-MX"))
        assertTrue(url.contains("include_adult=false"))
        assertTrue(url.contains("query=blue+movie"))
    }

    @Test fun rejectsEmptyOrExcessivelyLongQueries() {
        assertNull(CatalogPolicy.buildSearchUrl(" "))
        assertNull(CatalogPolicy.buildSearchUrl("x".repeat(121)))
        assertNotNull(CatalogPolicy.buildSearchUrl("x".repeat(120)))
    }

    @Test fun validatesMovieAndTvDetailsUrls() {
        assertEquals(
            "https://api.themoviedb.org/3/movie/603?language=es-MX",
            CatalogPolicy.detailsUrl("movie", 603)
        )
        assertEquals(
            "https://api.themoviedb.org/3/tv/1399?language=es-MX",
            CatalogPolicy.detailsUrl("tv", 1399)
        )
        assertNull(CatalogPolicy.detailsUrl("person", 603))
        assertNull(CatalogPolicy.detailsUrl("movie", -1))
    }

    @Test fun onlyBuildsSafeTmdbImageUrls() {
        assertEquals("https://image.tmdb.org/t/p/w500/poster.jpg", CatalogPolicy.imageUrl("/poster.jpg"))
        assertNull(CatalogPolicy.imageUrl("https://evil.example/poster.jpg"))
        assertNull(CatalogPolicy.imageUrl("/../poster.jpg"))
    }

    @Test fun extractsYearFromIsoDate() {
        assertEquals(2024, CatalogPolicy.yearFromDate("2024-06-10"))
        assertNull(CatalogPolicy.yearFromDate("unknown"))
        assertNull(CatalogPolicy.yearFromDate(null))
    }
}
