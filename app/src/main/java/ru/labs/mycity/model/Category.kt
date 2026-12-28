package ru.labs.mycity.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Category(
    val id: String,
    @param:StringRes val name: Int,
    @param:DrawableRes val icon: Int,
    @param:DrawableRes val cover: Int
)
