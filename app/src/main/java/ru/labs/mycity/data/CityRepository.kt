package ru.labs.mycity.data

import ru.labs.mycity.model.Category
import ru.labs.mycity.model.Place

class CityRepository {
    val categories: List<Category> = CityCatalog.categories
    private val byCategory = CityCatalog.places.groupBy { it.categoryId }
    private val byId = CityCatalog.places.associateBy { it.id }

    fun category(id: String): Category? = categories.firstOrNull { it.id == id }

    fun places(categoryId: String): List<Place> = byCategory[categoryId].orEmpty()

    fun place(id: String): Place? = byId[id]

    fun place(categoryId: String, placeId: String): Place? =
        place(placeId)?.takeIf { it.categoryId == categoryId }
}
