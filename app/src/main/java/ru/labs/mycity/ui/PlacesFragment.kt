package ru.labs.mycity.ui

import android.os.Bundle
import android.view.View
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import ru.labs.mycity.R
import ru.labs.mycity.databinding.FragmentSectionBinding

class PlacesFragment : SectionFragment() {
    private val args: PlacesFragmentArgs by navArgs()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val category = model.categories.firstOrNull { it.id == args.categoryId }
        with(FragmentSectionBinding.bind(view)) {
            if (category == null) {
                showText(null, getString(R.string.unavailable))
                return
            }
            showText(getString(category.name), null)
            model.places(category.id).forEach { place ->
                addRoute(place.name, category.icon) {
                    val nav = findNavController()
                    if (nav.currentDestination?.id == R.id.places) {
                        nav.navigate(PlacesFragmentDirections.showPlace(category.id, place.id))
                    }
                }
            }
        }
    }
}
