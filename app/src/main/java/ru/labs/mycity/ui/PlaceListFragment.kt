package ru.labs.mycity.ui

import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.NavDirections
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import ru.labs.mycity.MainActivity
import ru.labs.mycity.R
import ru.labs.mycity.databinding.FragmentListBinding
import ru.labs.mycity.databinding.RouteRowBinding
import ru.labs.mycity.model.Place

abstract class PlaceListFragment : Fragment(R.layout.fragment_list) {
    protected val model: CityViewModel by activityViewModels()

    protected fun FragmentListBinding.display(
        items: List<Place>,
        title: Int?,
        destination: Int,
        direction: (String, String) -> NavDirections
    ) {
        heading.isVisible = title != null
        title?.let { heading.setText(it) }
        viewCategories.isVisible = items.isEmpty()
        viewCategories.setOnClickListener { (requireActivity() as MainActivity).openCatalog() }
        list.layoutManager = GridLayoutManager(requireContext(), resources.getInteger(R.integer.columns))
        list.adapter = CityAdapter(items, RouteRowBinding::inflate) { place ->
            show(place, model.category(place).icon) {
                val nav = findNavController()
                if (nav.currentDestination?.id == destination) {
                    nav.navigate(direction(place.categoryId, place.id))
                }
            }
        }
    }
}
