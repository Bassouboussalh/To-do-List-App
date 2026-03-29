package com.boussalh.todolist.Domain.model

import androidx.compose.ui.graphics.Color

var ColorValue: Long = 0xFF2196F3

data class CategoryModel(
    var Id: Int = 0,
    var Name: String = "",
    var Color: Color = Color(ColorValue),
    var ImagePath: Int = 0
)