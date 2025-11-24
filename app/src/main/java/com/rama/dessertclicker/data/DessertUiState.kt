package com.rama.dessertclicker.data

import androidx.annotation.DrawableRes
import com.rama.dessertclicker.R


data class DessertUiState(
    val revenue: Int = 0,
    val dessertsSold: Int = 0,
    @DrawableRes val currentDessertImageId: Int = R.drawable.cupcake,
    val currentDessertIndex: Int = 0,
    val currentDessertPrice: Int = 5
)