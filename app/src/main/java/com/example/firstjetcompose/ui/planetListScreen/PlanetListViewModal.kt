package com.example.firstjetcompose.ui.planetListScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class PlanetListViewModel: ViewModel() {

    sealed interface UiEvent {
        data class NavigateToDetail(val name: String): UiEvent
    }

    private val _uiState = MutableStateFlow(PlanetModel.getPlanets());
    val uiState: StateFlow<List<PlanetModel>> = _uiState.asStateFlow()

    private val _event = Channel<UiEvent>()
    val event = _event.receiveAsFlow()

    fun onPlanetClick(name: String) {
        //
        viewModelScope.launch {
            _event.send(UiEvent.NavigateToDetail(name))
        }
    }
}