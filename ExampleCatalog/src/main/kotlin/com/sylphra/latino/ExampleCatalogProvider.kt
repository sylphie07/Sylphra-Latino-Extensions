package com.sylphra.latino

import com.lagradost.cloudstream3.MainAPI
import com.lagradost.cloudstream3.SearchResponse
import com.lagradost.cloudstream3.TvType

/**
 * Proveedor vacío de validación.
 *
 * No consulta páginas de terceros ni entrega enlaces de vídeo.
 * Se sustituirá por un conector de catálogo autorizado cuando se confirme
 * una API y sus condiciones de uso.
 */
class ExampleCatalogProvider : MainAPI() {
    override var mainUrl = "https://example.org/"
    override var name = "Sylphra Latino · Demo"
    override var lang = "es"
    override val supportedTypes = setOf(TvType.Movie, TvType.TvSeries)
    override val hasMainPage = false

    override suspend fun search(query: String): List<SearchResponse> = emptyList()
}
