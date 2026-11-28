package com.example.yandex

import android.content.Context
import androidx.activity.ComponentActivity
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.yandex.mapkit.geometry.Point
import com.yandex.mapkit.geometry.Polyline
import com.yandex.mapkit.map.CameraPosition
import com.yandex.mapkit.map.InputListener
import com.yandex.mapkit.map.Map
import com.yandex.mapkit.map.PolylineMapObject
import com.yandex.mapkit.mapview.MapView
import com.yandex.mapkit.map.PlacemarkMapObject

/** Работа с картой: поиск, маркеры, линия и расстояние. */
class MapController(context: Context) {

    val mapView = MapView(context)
    private val map = mapView.mapWindow.map
    private val searchService = SearchService()
    private val points = mutableListOf<Point>()
    private var line: PolylineMapObject? = null
    private var label: PlacemarkMapObject? = null

    // Расстояние между двумя последними маркерами, в метрах
    var distance by mutableStateOf<Float?>(null)
        private set

    // Слушатель хранится в поле: MapKit держит на него только слабую ссылку
    private val tapListener = object : InputListener {
        override fun onMapTap(map: Map, point: Point) {
            addMarker(point)
        }

        override fun onMapLongTap(map: Map, point: Point) {}
    }

    init {
        map.addInputListener(tapListener)
        (context as ComponentActivity).lifecycle.addObserver(MapLifecycle(mapView))
    }

    fun search(query: String) {
        searchService.find(query, map) { point ->
            addMarker(point)
            map.move(CameraPosition(point, 15f, 0f, 0f))
        }
    }

    fun clear() {
        map.mapObjects.clear()
        points.clear()
        line = null
        distance = null
        label = null
    }

    private fun addMarker(point: Point) {
        map.mapObjects.addPlacemark(point)
        points.add(point)
        updateLine()
    }

    private fun updateLine() {
        line?.let { map.mapObjects.remove(it) }
        line = null
        label?.let { map.mapObjects.remove(it) }
        label = null
        distance = null
        if (points.size < 3) return

        val a = points[points.size - 3]
        val b = points[points.size - 2]
        val c = points.last()
        val total = (length(a, b) + length(b, c) + length(c, a)).toFloat()
        line = map.mapObjects.addPolyline(Polyline(listOf(a, b,c,a)))
        distance = total
        label = map.mapObjects.addPlacemark(
            Point((b.latitude + c.latitude) / 2, (b.longitude + c.longitude) / 2)
        ).apply { setText("${total.toInt()} м") }
    }
    private fun length(p: Point, q: Point): Double {
        val dx = q.longitude - p.longitude
        val dy = q.latitude - p.latitude
        return Math.sqrt(dx * dx + dy * dy) * 111320
    }
}