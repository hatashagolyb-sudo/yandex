package com.example.yandex

import android.app.Application
import com.yandex.mapkit.MapKitFactory

class MapApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        MapKitFactory.setApiKey("e513ec82-2a82-4fb7-b648-cbc2ac690c55")
        MapKitFactory.initialize(this)
    }
}