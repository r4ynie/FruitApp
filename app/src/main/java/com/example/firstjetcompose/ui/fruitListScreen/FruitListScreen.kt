package com.example.firstjetcompose.ui.fruitListScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel



@Composable
fun FruitListScreen(
    viewModel: FruitListViewModel = viewModel(),
    onFruitClick: (String) -> Unit
) {

    val fruits by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Text(
            text = "Fruit",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(20.dp)
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(12.dp)
        ) {

            items(fruits, key = { it.name }) { fruit ->

                FruitItemView(
                    fruit = fruit,
                    onClick = {
                        onFruitClick(fruit.name)
                    }
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )
            }
        }
    }
}

@Composable
fun FruitItemView(
    fruit: FruitModel,
    onClick: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(8.dp)
    ) {

        Image(
            painter = painterResource(id = fruit.imgRes),
            contentDescription = fruit.name,
            modifier = Modifier
                .size(80.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(
            modifier = Modifier.width(12.dp)
        )

        Column {

            Text(
                text = fruit.name,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(4.dp)
            )

            Text(
                text = getFruitDescription(fruit.name),
                fontSize = 14.sp,
                color = Color.Gray,
                lineHeight = 20.sp,
                maxLines = 3
            )
        }
    }
}

fun getFruitDescription(name: String): String {

    return when (name) {

        "Blueberry" ->
            "Blueberries are sweet, nutritious and wildly popular fruit all over the world."

        "Strawberry" ->
            "Widely appreciated for its characteristic aroma, red color, juicy texture, and sweetness."

        "Lemon" ->
            "There's no doubt lemons are delicious, but does adding them to water make you healthier?"

        "Plum" ->
            "Plums are a very nutritious fruit. An excellent source of vitamins, minerals, fiber and antioxidants."

        "Lime" ->
            "Sour, round, and bright green citrus fruits. Limes are high in vitamin C, antioxidants, and other nutrients."

        "Pomegranate" ->
            "Sweet, bell-shaped fruits that have been enjoyed since ancient times. They can be eaten crisp or soft."

        "Pear" ->
            "Sweet, bell-shaped fruits that have been enjoyed since ancient times. They can be eaten crisp or soft."

        "Gooseberry" ->
            "Sweet, bell-shaped fruits that have been enjoyed since ancient times. They can be eaten crisp or soft."

        "Mango" ->
            "Sweet, bell-shaped fruits that have been enjoyed since ancient times. They can be eaten crisp or soft."

        "Watermelon" ->
            "Sweet, bell-shaped fruits that have been enjoyed since ancient times. They can be eaten crisp or soft."

        "Cherry" ->
            "Sweet, bell-shaped fruits that have been enjoyed since ancient times. They can be eaten crisp or soft."

        "Grapefruit" ->
            "Sweet, bell-shaped fruits that have been enjoyed since ancient times. They can be eaten crisp or soft."

        "Apple" ->
            "Apples are one of the most popular, and exceptionally healthy fruit for good reason."

        else -> ""
    }
}