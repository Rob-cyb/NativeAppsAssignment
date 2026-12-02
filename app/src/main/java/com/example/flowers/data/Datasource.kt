package com.example.flowers.data


import com.example.flowers.R
import com.example.flowers.model.Flower

class Datasource() {

    fun loadFlowers(): List<Flower>{
        return listOf<Flower>(
            Flower(R.drawable.rose),
            Flower(R.drawable.tulip),
            Flower(R.drawable.snowdrop),
            Flower(R.drawable.forgetmenot),
            Flower(R.drawable.peony),
            Flower(R.drawable.lily)
        )
    }
}