package com.example.flowers.model

import androidx.lifecycle.ViewModel
import com.example.flowers.data.Datasource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class FlowerViewModel : ViewModel() {

    private val flowers: List<Flower> = Datasource().loadFlowers()
    private var currentIndex: Int = 0

    private val _uiState = MutableStateFlow(FlowerUiState(currentFlower = flowers[currentIndex]))
    val uiState: StateFlow<FlowerUiState> = _uiState.asStateFlow()

    fun onFlowerClicked() {
        currentIndex = (currentIndex + 1) % flowers.size

        _uiState.update { currentState ->
            currentState.copy(currentFlower = flowers[currentIndex])
        }
    }
}

data class FlowerUiState(
    val currentFlower: Flower
)