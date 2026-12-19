package com.example.firstjetcompose.ui.fruitListScreen

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class FruitListViewModel : ViewModel() {

    private val _uiState =
        MutableStateFlow(FruitModel.getPlanets())

    val uiState: StateFlow<List<FruitModel>> =
        _uiState.asStateFlow()

    private val _selectedFruit =
        MutableStateFlow(FruitModel.getPlanets().first())

    val selectedFruit: StateFlow<FruitModel> =
        _selectedFruit.asStateFlow()

    fun onFruitClick(fruit: FruitModel) {

        _selectedFruit.value = fruit
    }
}