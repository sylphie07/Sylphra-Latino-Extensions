version = 3

cloudstream {
    description = "Catálogo de películas y series mediante TMDB. Metadatos localizados en español latinoamericano; no verifica pistas de audio ni incluye reproducción."
    authors = listOf("Sylphra")
    status = 3
    tvTypes = listOf("Movie", "TvSeries")
    language = "es"
}

dependencies {
    testImplementation("junit:junit:4.13.2")
}
