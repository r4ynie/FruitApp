package com.example.firstjetcompose.ui.fruitDetail

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstjetcompose.ui.fruitListScreen.FruitModel
import com.example.firstjetcompose.ui.fruitListScreen.getFruitDescription

@Composable
fun FruitDetailScreen(
    fruitName: String
) {

    val fruit = FruitModel.getPlanets()
        .find { it.name == fruitName }

    if (fruit == null) {
        Text("Fruit not found")
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {

        Image(
            painter = painterResource(id = fruit.imgRes),
            contentDescription = fruit.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Text(
                text = fruit.name,
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2979FF)
            )

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            Text(
                text = getFruitDescription(fruit.name),
                fontSize = 18.sp,
                lineHeight = 28.sp
            )

            Spacer(
                modifier = Modifier.height(24.dp)
            )
        }
    }
}