package com.example.firstjetcompose.navigation

import kotlinx.serialization.Serializable

sealed interface AppRoute {

    @Serializable
    object AuthGraph : AppRoute

    @Serializable
    object MainGraph : AppRoute

    @Serializable
    object Login : AppRoute

    @Serializable
    object PlanetList : AppRoute

    @Serializable
    data class PlanetDetail(
        val id: String
    ) : AppRoute

    @Serializable
    object FruitList : AppRoute

    @Serializable
    data class FruitDetail(
        val name: String
    ) : AppRoute
}