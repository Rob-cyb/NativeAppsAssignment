package com.example.flowers.model

import androidx.annotation.DrawableRes

data class Flower(
    @DrawableRes val imageResourceId: Int,
    val name: String = ""
)