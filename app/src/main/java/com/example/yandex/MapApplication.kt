package com.example.yandex

import android.app.Application
import com.yandex.mapkit.MapKitFactory

class MapApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        MapKitFactory.setApiKey("/")
        MapKitFactory.initialize(this)
    }
}