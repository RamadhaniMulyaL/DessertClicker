package com.rama.dessertclicker.data

import com.rama.dessertclicker.R
import com.rama.dessertclicker.model.Dessert

object Datasource {
    val dessertList = listOf(
        Dessert(R.drawable.cupcake, 5, 0),
        Dessert(R.drawable.donut, 10, 5),
        Dessert(R.drawable.eclair, 15, 20),
        Dessert(R.drawable.froyo, 30, 50),
        Dessert(R.drawable.gingerbread, 50, 100),
        Dessert(R.drawable.honeycomb, 70, 200),
        Dessert(R.drawable.icecreamsandwich, 120, 500),
        Dessert(R.drawable.jellybean, 200, 1000),
        Dessert(R.drawable.kitkat, 300, 2000),
        Dessert(R.drawable.lollipop, 500, 5000),
        Dessert(R.drawable.marshmallow, 800, 8000),
        Dessert(R.drawable.nougat, 1500, 10000),
        Dessert(R.drawable.oreo, 2000, 15000)
    )
}