package ru.labs.mycity.ui

import androidx.lifecycle.ViewModel
import ru.labs.mycity.data.CityRepository

class CityViewModel(private val repository: CityRepository = CityRepository()) : ViewModel() {
    val categories = repository.categories
    val placeCount = categories.sumOf { repository.places(it.id).size }

    fun places(categoryId: String) = repository.places(categoryId)

    fun place(categoryId: String, placeId: String) = repository.place(categoryId, placeId)
}
