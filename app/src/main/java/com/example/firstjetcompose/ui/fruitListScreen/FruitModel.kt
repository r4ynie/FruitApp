package com.example.firstjetcompose.ui.fruitListScreen

import androidx.annotation.DrawableRes
import com.example.firstjetcompose.R


data class FruitModel(
    val name: String,
    val moonCount: Int,
    @DrawableRes val imgRes: Int
) {
    companion object {
        fun getPlanets(): ArrayList<FruitModel> {
            return arrayListOf(
                FruitModel("Apple", 0, R.drawable.apple),
                FruitModel("Blueberry", 0, R.drawable.blueberry),
                FruitModel("Cherry", 1, R.drawable.cherry),
                FruitModel("Gooseberry", 2, R.drawable.gooseberry),
                FruitModel("Grapefruit", 79, R.drawable.grapefruit),
                FruitModel("Lemon", 83, R.drawable.lemon),
                FruitModel("Lime", 27, R.drawable.lime),
                FruitModel("Mango", 14, R.drawable.mango),
                FruitModel("Pear", 0, R.drawable.pear),
                FruitModel("Plum", 0, R.drawable.plum),
                FruitModel("Pomegranate", 1, R.drawable.pomegranate),
                FruitModel("Strawberry", 2, R.drawable.strawberry),
                FruitModel("Watermelon", 79, R.drawable.watermelon),
            )
        }
    }
}