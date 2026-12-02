package com.sylphra.latino

import android.content.Context
import com.lagradost.cloudstream3.plugins.CloudstreamPlugin
import com.lagradost.cloudstream3.plugins.Plugin

@CloudstreamPlugin
class ExampleCatalogPlugin : Plugin() {
    override fun load(context: Context) {
        registerMainAPI(ExampleCatalogProvider())
    }
}
