package com.example.yandex

import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import com.yandex.mapkit.MapKitFactory
import com.yandex.mapkit.mapview.MapView

/** Запускает и останавливает MapKit вместе с жизненным циклом Activity. */
class MapLifecycle(private val mapView: MapView) : DefaultLifecycleObserver {

    override fun onStart(owner: LifecycleOwner) {
        MapKitFactory.getInstance().onStart()
        mapView.onStart()
    }

    override fun onStop(owner: LifecycleOwner) {
        mapView.onStop()
        MapKitFactory.getInstance().onStop()
    }
}