package ru.labs.mycity.ui

import androidx.lifecycle.ViewModel
import ru.labs.mycity.data.CityRepository
import ru.labs.mycity.model.Place

class CityViewModel(private val repository: CityRepository = CityRepository()) : ViewModel() {
    val categories = repository.categories
    val placeCount = categories.sumOf { repository.places(it.id).size }
    val highlights = categories.map { repository.places(it.id).first() }

    fun category(place: Place) = requireNotNull(repository.category(place.categoryId))

    fun saved(ids: Set<String>) = categories.flatMap { places(it.id) }.filter { it.id in ids }

    fun places(categoryId: String) = repository.places(categoryId)

    fun place(categoryId: String, placeId: String) = repository.place(categoryId, placeId)
}
