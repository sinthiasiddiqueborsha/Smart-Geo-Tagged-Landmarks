package com.example.smartlandmarks

import android.app.Application
import org.osmdroid.config.Configuration
import java.io.File

class SmartLandmarksApp : Application() {
    override fun onCreate() {
        super.onCreate()
        
        val osmConfig = Configuration.getInstance()
        osmConfig.load(applicationContext, getSharedPreferences("osm_pref", MODE_PRIVATE))

        // Fix for Android 10+ scoped storage crash in OSMDroid
        try {
            val basePath = File(applicationContext.filesDir, "osmdroid")
            if (!basePath.exists()) basePath.mkdirs()
            osmConfig.osmdroidBasePath = basePath

            val tileCache = File(basePath, "tiles")
            if (!tileCache.exists()) tileCache.mkdirs()
            osmConfig.osmdroidTileCache = tileCache
        } catch (e: Exception) {
            e.printStackTrace()
        }

        // MUST set userAgentValue to a unique non-com.example identifier to satisfy OpenStreetMap Tile Usage Policy (avoids 403 Access Blocked)
        osmConfig.userAgentValue = "SmartLandmarksApp/1.0 (Android; CSE489)"
    }
}
