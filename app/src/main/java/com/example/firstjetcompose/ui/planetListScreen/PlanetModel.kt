package com.example.firstjetcompose.ui.planetListScreen

import androidx.annotation.DrawableRes
import com.example.firstjetcompose.R


data class PlanetModel(
    val name: String,
    val moonCount: Int,
    @DrawableRes val imgRes: Int
) {
    companion object {
        fun getPlanets(): ArrayList<PlanetModel> {
            return arrayListOf(
                PlanetModel("Mercury", 0, R.drawable.mercury),
                PlanetModel("Venus", 0, R.drawable.venus),
                PlanetModel("Earth", 1, R.drawable.earth),
                PlanetModel("Mars", 2, R.drawable.mars),
                PlanetModel("Jupiter", 79, R.drawable.jupiter),
                PlanetModel("Saturn", 83, R.drawable.saturn),
                PlanetModel("Uranus", 27, R.drawable.uranus),
                PlanetModel("Neptune", 14, R.drawable.neptune)
            )
        }
    }
}