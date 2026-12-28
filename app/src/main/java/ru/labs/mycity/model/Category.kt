package ru.labs.mycity.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Category(
    val id: String,
    @StringRes val name: Int,
    @DrawableRes val icon: Int,
    @DrawableRes val cover: Int
)
