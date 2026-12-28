package ru.labs.mycity

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import ru.labs.mycity.data.CityCatalog
import ru.labs.mycity.data.CityRepository
import ru.labs.mycity.ui.CityViewModel

class CityRepositoryTest {
    private val repository = CityRepository()
    private val model = CityViewModel(repository)

    @Test
    fun categoriesHaveFiveDistinctIds() {
        assertEquals(5, model.categories.size)
        assertEquals(5, model.categories.map { it.id }.toSet().size)
        model.categories.forEach { assertEquals(it, repository.category(it.id)) }
    }

    @Test
    fun eachCategoryContainsFivePlaces() {
        assertEquals(25, CityCatalog.places.size)
        assertEquals(25, model.placeCount)
        model.categories.forEach { assertEquals(5, model.places(it.id).size) }
    }

    @Test
    fun everyPlaceHasAUniqueIdAndCanBeOpenedFromItsCategory() {
        assertEquals(25, CityCatalog.places.map { it.id }.toSet().size)
        CityCatalog.places.forEach {
            assertTrue(it.id.isNotBlank())
            assertTrue(it in model.places(it.categoryId))
            assertEquals(it, model.place(it.categoryId, it.id))
        }
    }

    @Test
    fun invalidRoutesReturnNoContent() {
        assertTrue(model.places("unknown").isEmpty())
        assertNull(repository.category("unknown"))
        assertNull(repository.place("unknown"))
        assertNull(model.place("parks", "arsenal"))
    }

    @Test
    fun eachCategoryHasAPhotographedPlace() {
        assertEquals(6, CityCatalog.places.count { it.photo != null })
        model.categories.forEach { category ->
            assertTrue(model.places(category.id).any { it.photo != null })
        }
    }

    @Test
    fun highlightsCoverEveryCategoryWithAPhoto() {
        assertEquals("water", model.highlights.first().id)
        assertEquals(model.categories, model.highlights.map { model.category(it) })
        assertTrue(model.highlights.all { it.photo != null })
    }

    @Test
    fun savedPlacesFollowCatalogOrderAndIgnoreUnknownIds() {
        val places = model.saved(setOf("opera", "missing", "kirov", "arsenal"))
        assertEquals(listOf("kirov", "arsenal", "opera"), places.map { it.id })
        assertTrue(model.saved(emptySet()).isEmpty())
    }

    @Test
    fun everyRecommendationHasDisplayResources() {
        CityCatalog.places.forEach {
            assertTrue(listOf(it.name, it.summary, it.description, it.address, it.source).all { id -> id != 0 })
            assertTrue(model.category(it).icon != 0)
        }
    }
}
