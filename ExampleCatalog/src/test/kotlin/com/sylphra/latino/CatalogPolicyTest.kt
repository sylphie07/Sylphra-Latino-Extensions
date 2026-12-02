package com.sylphra.latino

import org.junit.Assert.*
import org.junit.Test

class CatalogPolicyTest {
    @Test fun acceptsExplicitLatinAmericanLocales() {
        listOf("es-419", "es-MX", "es_AR", "es-BO", "es-PE", "es-CL").forEach {
            assertTrue("Expected acceptance for $it", CatalogPolicy.isLatinAmericanSpanish(listOf(it)))
        }
    }

    @Test fun acceptsExplicitLatinAmericanLabels() {
        listOf("Latin American Spanish", "Español latinoamericano", "espanol de latinoamerica").forEach {
            assertTrue("Expected acceptance for $it", CatalogPolicy.isLatinAmericanSpanish(listOf(it)))
        }
    }

    @Test fun rejectsGenericOrNonLatinSpanish() {
        listOf("spa", "es", "Spanish", "es-ES", "es-GQ", "Castilian").forEach {
            assertFalse("Expected rejection for $it", CatalogPolicy.isLatinAmericanSpanish(listOf(it)))
        }
    }

    @Test fun validatesIdentifiers() {
        assertTrue(CatalogPolicy.isValidIdentifier("movie_2024-01"))
        assertFalse(CatalogPolicy.isValidIdentifier(""))
        assertFalse(CatalogPolicy.isValidIdentifier("../other"))
        assertFalse(CatalogPolicy.isValidIdentifier("contains/slash"))
        assertFalse(CatalogPolicy.isValidIdentifier("x".repeat(81)))
    }

    @Test fun extractsIdentifierOnlyFromCanonicalDetailsUrls() {
        assertEquals("movie_2024", CatalogPolicy.identifierFromDetailsUrl("https://archive.org/details/movie_2024"))
        assertEquals("movie-2024", CatalogPolicy.identifierFromDetailsUrl("https://archive.org/details/movie-2024/"))
        assertNull(CatalogPolicy.identifierFromDetailsUrl("http://archive.org/details/movie"))
        assertNull(CatalogPolicy.identifierFromDetailsUrl("https://evil.example/details/movie"))
        assertNull(CatalogPolicy.identifierFromDetailsUrl("https://archive.org.evil.example/details/movie"))
        assertNull(CatalogPolicy.identifierFromDetailsUrl("https://user@archive.org/details/movie"))
        assertNull(CatalogPolicy.identifierFromDetailsUrl("https://archive.org/details/movie?next=other"))
        assertNull(CatalogPolicy.identifierFromDetailsUrl("https://archive.org/details/a%2Fb"))
        assertNull(CatalogPolicy.identifierFromDetailsUrl("https://archive.org:443/details/movie"))
        assertNull(CatalogPolicy.identifierFromDetailsUrl("https://archive.org/details/../movie"))
        assertNull(CatalogPolicy.identifierFromDetailsUrl("https://archive.org/metadata/movie"))
    }

    @Test fun escapesLuceneOperatorsInsideUserQuery() {
        val escaped = CatalogPolicy.escapeLucenePhrase("title:(test) +film \\path")
        assertEquals("title\\:\\(test\\) \\+film \\\\path", escaped)
    }

    @Test fun normalizesSearchWhitespaceAndBuildsEncodedQuery() {
        val url = CatalogPolicy.buildSearchUrl("  blue   movie  ", "https://archive.org")!!
        assertTrue(url.startsWith("https://archive.org/advancedsearch.php?q="))
        assertTrue(url.contains("&rows=50&page=1&output=json"))
        val decodedQuery = java.net.URLDecoder.decode(url.substringAfter("?q=").substringBefore("&"), "UTF-8")
        assertTrue(decodedQuery.contains("mediatype:movies"))
        assertTrue(decodedQuery.contains("title:\"blue movie\""))
        assertFalse(decodedQuery.contains("licenseurl"))
    }

    @Test fun rejectsEmptyOrExcessivelyLongQueries() {
        assertNull(CatalogPolicy.buildSearchUrl("  ", "https://archive.org"))
        assertNull(CatalogPolicy.buildSearchUrl("x".repeat(121), "https://archive.org"))
        assertNotNull(CatalogPolicy.buildSearchUrl("x".repeat(120), "https://archive.org"))
    }
}
