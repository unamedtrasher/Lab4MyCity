package ru.labs.mycity.data

import ru.labs.mycity.R
import ru.labs.mycity.model.Category
import ru.labs.mycity.model.Place

internal object CityCatalog {
    val categories = listOf(
        Category("landmarks", R.string.category_landmarks, R.drawable.ic_landmarks, R.drawable.photo_church),
        Category("parks", R.string.category_parks, R.drawable.ic_parks, R.drawable.photo_park),
        Category("museums", R.string.category_museums, R.drawable.ic_museums, R.drawable.photo_ars),
        Category("food", R.string.category_food, R.drawable.ic_food, R.drawable.photo_food),
        Category("leisure", R.string.category_leisure, R.drawable.ic_leisure, R.drawable.photo_theatre),
    )

    val places = listOf(
        Place(
            id = "water", categoryId = "landmarks",
            name = R.string.water_name, address = R.string.water_address,
            summary = R.string.water_summary, description = R.string.water_description,
            source = R.string.source_public_spaces, photo = R.drawable.photo_pond
        ),
        Place(
            id = "towers", categoryId = "landmarks",
            name = R.string.towers_name, address = R.string.towers_address,
            summary = R.string.towers_summary, description = R.string.towers_description,
            source = R.string.source_city_guide
        ),
        Place(
            id = "domes", categoryId = "landmarks",
            name = R.string.domes_name, address = R.string.domes_address,
            summary = R.string.domes_summary, description = R.string.domes_description,
            source = R.string.source_city_guide, photo = R.drawable.photo_church
        ),
        Place(
            id = "square", categoryId = "landmarks",
            name = R.string.square_name, address = R.string.square_address,
            summary = R.string.square_summary, description = R.string.square_description,
            source = R.string.source_public_spaces
        ),
        Place(
            id = "masters", categoryId = "landmarks",
            name = R.string.masters_name, address = R.string.masters_address,
            summary = R.string.masters_summary, description = R.string.masters_description,
            source = R.string.source_city_guide
        ),
        Place(
            id = "kirov", categoryId = "parks",
            name = R.string.kirov_name, address = R.string.kirov_address,
            summary = R.string.kirov_summary, description = R.string.kirov_description,
            source = R.string.source_kirov_park, photo = R.drawable.photo_park
        ),
        Place(
            id = "garden", categoryId = "parks",
            name = R.string.garden_name, address = R.string.garden_address,
            summary = R.string.garden_summary, description = R.string.garden_description,
            source = R.string.source_city_guide
        ),
        Place(
            id = "open", categoryId = "parks",
            name = R.string.open_name, address = R.string.open_address,
            summary = R.string.open_summary, description = R.string.open_description,
            source = R.string.source_public_spaces
        ),
        Place(
            id = "tarasov", categoryId = "parks",
            name = R.string.tarasov_name, address = R.string.tarasov_address,
            summary = R.string.tarasov_summary, description = R.string.tarasov_description,
            source = R.string.source_public_spaces
        ),
        Place(
            id = "victory", categoryId = "parks",
            name = R.string.victory_name, address = R.string.victory_address,
            summary = R.string.victory_summary, description = R.string.victory_description,
            source = R.string.source_city_guide
        ),
        Place(
            id = "arsenal", categoryId = "museums",
            name = R.string.arsenal_name, address = R.string.arsenal_address,
            summary = R.string.arsenal_summary, description = R.string.arsenal_description,
            source = R.string.source_national_museum, photo = R.drawable.photo_ars
        ),
        Place(
            id = "city", categoryId = "museums",
            name = R.string.city_name, address = R.string.city_address,
            summary = R.string.city_summary, description = R.string.city_description,
            source = R.string.source_city_guide
        ),
        Place(
            id = "arts", categoryId = "museums",
            name = R.string.arts_name, address = R.string.arts_address,
            summary = R.string.arts_summary, description = R.string.arts_description,
            source = R.string.source_city_guide
        ),
        Place(
            id = "moto", categoryId = "museums",
            name = R.string.moto_name, address = R.string.moto_address,
            summary = R.string.moto_summary, description = R.string.moto_description,
            source = R.string.source_city_guide
        ),
        Place(
            id = "kalash", categoryId = "museums",
            name = R.string.kalash_name, address = R.string.kalash_address,
            summary = R.string.kalash_summary, description = R.string.kalash_description,
            source = R.string.source_city_guide
        ),
        Place(
            id = "bake", categoryId = "food",
            name = R.string.bake_name, address = R.string.bake_address,
            summary = R.string.bake_summary, description = R.string.bake_description,
            source = R.string.source_food_guide, photo = R.drawable.photo_food
        ),
        Place(
            id = "korka", categoryId = "food",
            name = R.string.korka_name, address = R.string.korka_address,
            summary = R.string.korka_summary, description = R.string.korka_description,
            source = R.string.source_food_guide
        ),
        Place(
            id = "pelmen", categoryId = "food",
            name = R.string.pelmen_name, address = R.string.pelmen_address,
            summary = R.string.pelmen_summary, description = R.string.pelmen_description,
            source = R.string.source_food_guide
        ),
        Place(
            id = "taste", categoryId = "food",
            name = R.string.taste_name, address = R.string.taste_address,
            summary = R.string.taste_summary, description = R.string.taste_description,
            source = R.string.source_food_guide
        ),
        Place(
            id = "ship", categoryId = "food",
            name = R.string.ship_name, address = R.string.ship_address,
            summary = R.string.ship_summary, description = R.string.ship_description,
            source = R.string.source_food_guide
        ),
        Place(
            id = "opera", categoryId = "leisure",
            name = R.string.opera_name, address = R.string.opera_address,
            summary = R.string.opera_summary, description = R.string.opera_description,
            source = R.string.source_city_guide, photo = R.drawable.photo_theatre
        ),
        Place(
            id = "zoo", categoryId = "leisure",
            name = R.string.zoo_name, address = R.string.zoo_address,
            summary = R.string.zoo_summary, description = R.string.zoo_description,
            source = R.string.source_city_guide
        ),
        Place(
            id = "drama", categoryId = "leisure",
            name = R.string.drama_name, address = R.string.drama_address,
            summary = R.string.drama_summary, description = R.string.drama_description,
            source = R.string.source_city_guide
        ),
        Place(
            id = "puppet", categoryId = "leisure",
            name = R.string.puppet_name, address = R.string.puppet_address,
            summary = R.string.puppet_summary, description = R.string.puppet_description,
            source = R.string.source_city_guide
        ),
        Place(
            id = "national", categoryId = "leisure",
            name = R.string.national_name, address = R.string.national_address,
            summary = R.string.national_summary, description = R.string.national_description,
            source = R.string.source_city_guide
        ),
    )
}
