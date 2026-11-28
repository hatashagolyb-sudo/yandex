package com.example.yandex

import com.yandex.mapkit.geometry.Point
import com.yandex.mapkit.map.Map
import com.yandex.mapkit.map.VisibleRegionUtils
import com.yandex.mapkit.search.Response
import com.yandex.mapkit.search.SearchFactory
import com.yandex.mapkit.search.SearchManagerType
import com.yandex.mapkit.search.SearchOptions
import com.yandex.mapkit.search.Session
import com.yandex.runtime.Error

/** Поиск адреса через Yandex Search. */
class SearchService {

    private val manager = SearchFactory.getInstance()
        .createSearchManager(SearchManagerType.COMBINED)
    private var session: Session? = null

    fun find(query: String, map: Map, onFound: (Point) -> Unit) {
        val area = VisibleRegionUtils.toPolygon(map.visibleRegion)
        session = manager.submit(query, area, SearchOptions(), object : Session.SearchListener {
            override fun onSearchResponse(response: Response) {
                val point = response.collection.children
                    .firstOrNull()?.obj?.geometry?.firstOrNull()?.point
                if (point != null) onFound(point)
            }

            override fun onSearchError(error: Error) {}
        })
    }
}