package ru.labs.mycity.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Place(
    val id: String,
    val categoryId: String,
    @param:StringRes val name: Int,
    @param:StringRes val address: Int,
    @param:StringRes val summary: Int,
    @param:StringRes val description: Int,
    @param:StringRes val source: Int,
    @param:DrawableRes val photo: Int? = null
)
