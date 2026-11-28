package com.example.yandex

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView

@Composable
fun MapScreen() {
    val context = LocalContext.current
    val controller = remember { MapController(context) }
    var query by remember { mutableStateOf("") }

    val distance = controller.distance
    val info = if (distance == null) {
        "Поставьте 2 маркера"
    } else {
        "Расстояние: ${distance.toInt()} м"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(8.dp)
    ) {
        Row {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("Адрес") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            Button(
                onClick = { controller.search(query) },
                modifier = Modifier.padding(start = 8.dp)
            ) {
                Text("Найти")
            }
        }

        AndroidView(
            factory = { controller.mapView },
            modifier = Modifier
                .weight(1f)
                .padding(vertical = 8.dp)
        )

        Row {
            Text(
                text = info,
                modifier = Modifier.weight(1f)
            )
            Button(onClick = { controller.clear() }) {
                Text("Очистить")
            }
        }
    }
}