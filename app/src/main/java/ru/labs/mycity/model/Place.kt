package ru.labs.mycity.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Place(
    val id: String,
    val categoryId: String,
    @StringRes val name: Int,
    @StringRes val address: Int,
    @StringRes val summary: Int,
    @StringRes val description: Int,
    @StringRes val source: Int,
    @DrawableRes val photo: Int? = null
)
