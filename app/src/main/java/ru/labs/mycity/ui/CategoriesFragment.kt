package ru.labs.mycity.ui

import android.os.Bundle
import android.view.View
import androidx.navigation.fragment.findNavController
import ru.labs.mycity.R
import ru.labs.mycity.databinding.FragmentSectionBinding

class CategoriesFragment : SectionFragment() {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        with(FragmentSectionBinding.bind(view)) {
            showText(null, getString(R.string.total, model.categories.size, model.placeCount))
            model.categories.forEach { category ->
                addRoute(category.name, category.icon) {
                    val nav = findNavController()
                    if (nav.currentDestination?.id == R.id.categories) {
                        nav.navigate(CategoriesFragmentDirections.showPlaces(category.id))
                    }
                }
            }
        }
    }
}
