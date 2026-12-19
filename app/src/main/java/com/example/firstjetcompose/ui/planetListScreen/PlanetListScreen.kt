package com.example.firstjetcompose.ui.planetListScreen

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.firstjetcompose.R


@Composable
fun PlanetListScreen(viewModel: PlanetListViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LazyColumn {
        items(uiState, key = {it.name}) {
            PlanetItemView(it) {
                Log.d("Planet item", "Plane: ${it.name}")
            }
        }
    }
}

@Composable
fun  PlanetItemView(item: PlanetModel, handleItemClick: (PlanetModel) -> Unit) {
    Row(modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 20.dp, vertical = 15.dp)
        .clickable{ handleItemClick(item) }) {
        Image(
            painter = painterResource(id = item.imgRes),
            contentDescription = "Planet Image",
            contentScale = ContentScale.Fit,
            modifier = Modifier.size(100.dp)
        )

        Column(
            modifier = Modifier.padding(top = 5.dp, start = 15.dp)
        ) {
            Text(
                item.name,
                fontSize = 30.sp,
            )

            Text(
                "${item.moonCount} ${if (item.moonCount > 1) "moons" else "moon" }",
                fontSize = 20.sp,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PlanetPreview() {
    MaterialTheme {
//        PlanetItemView(PlanetModel.getPlanets().get(1))
        PlanetListScreen()
    }
}
