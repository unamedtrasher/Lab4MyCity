package ru.labs.mycity.ui

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import ru.labs.mycity.MainActivity
import ru.labs.mycity.R
import ru.labs.mycity.databinding.FragmentHomeBinding
import ru.labs.mycity.databinding.RouteRowBinding
import ru.labs.mycity.model.Place

class HomeFragment : Fragment(R.layout.fragment_home) {
    private val model: CityViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        with(FragmentHomeBinding.bind(view)) {
            val main = model.highlights.first()
            featured.setText(main.name)
            hero.setOnClickListener { open(main) }
            viewCategories.setOnClickListener { (requireActivity() as MainActivity).openCatalog() }
            model.highlights.drop(1).forEach { place ->
                val row = RouteRowBinding.inflate(layoutInflater, entries, true)
                row.show(place, model.category(place).icon) { open(place) }
            }
        }
    }

    private fun open(place: Place) {
        val nav = findNavController()
        if (nav.currentDestination?.id == R.id.home) {
            nav.navigate(HomeFragmentDirections.openFeatured(place.categoryId, place.id))
        }
    }
}
