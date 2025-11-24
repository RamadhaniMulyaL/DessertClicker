package com.rama.dessertclicker.ui

import androidx.lifecycle.ViewModel
import com.rama.dessertclicker.data.Datasource
import com.rama.dessertclicker.data.DessertUiState
import com.rama.dessertclicker.model.Dessert
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class DessertViewModel : ViewModel() {
    private val allDesserts = Datasource.dessertList

    private val _uiState = MutableStateFlow(DessertUiState())
    val dessertUiState: StateFlow<DessertUiState> = _uiState.asStateFlow()

    fun onDessertClicked() {
        _uiState.update { currentState ->
            val dessertsSold = currentState.dessertsSold + 1
            val revenue = currentState.revenue + currentState.currentDessertPrice
            currentState.copy(
                dessertsSold = dessertsSold,
                revenue = revenue
            )
        }

        updateDessertIndex()
    }

    private fun updateDessertIndex() {
        val currentDessertIndex = _uiState.value.currentDessertIndex
        val currentDessertsSold = _uiState.value.dessertsSold

        val nextDessertIndex = getNextDessertIndex(currentDessertIndex, currentDessertsSold)

        if (nextDessertIndex != currentDessertIndex) {
            val nextDessert = allDesserts[nextDessertIndex]
            _uiState.update { currentState ->
                currentState.copy(
                    currentDessertIndex = nextDessertIndex,
                    currentDessertImageId = nextDessert.imageId,
                    currentDessertPrice = nextDessert.price
                )
            }
        }
    }

    private fun getNextDessertIndex(currentDessertIndex: Int, dessertsSold: Int): Int {
        var nextDessertIndex = currentDessertIndex
        var nextDessert = allDesserts[nextDessertIndex]

        while (dessertsSold >= nextDessert.startProductionAmount) {
            nextDessertIndex++

            if (nextDessertIndex >= allDesserts.size) {

                return 0
            }
            nextDessert = allDesserts[nextDessertIndex]
        }
        return nextDessertIndex
    }
}