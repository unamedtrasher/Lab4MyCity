package ru.labs.mycity.ui

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import ru.labs.mycity.R
import ru.labs.mycity.databinding.CategoryTileBinding
import ru.labs.mycity.databinding.FragmentListBinding

class CategoriesFragment : Fragment(R.layout.fragment_list) {
    private val model: CityViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        with(FragmentListBinding.bind(view)) {
            heading.text = getString(R.string.total, model.categories.size, model.placeCount)
            heading.textSize = 14f
            val columns = resources.getInteger(R.integer.tiles)
            val grid = GridLayoutManager(requireContext(), columns)
            grid.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
                override fun getSpanSize(position: Int) = if (position == 0) 2 else 1
            }
            list.layoutManager = grid
            list.adapter = CityAdapter(model.categories, CategoryTileBinding::inflate) { category ->
                photo.setImageResource(category.cover)
                name.setText(category.name)
                root.setOnClickListener {
                    val nav = findNavController()
                    if (nav.currentDestination?.id == R.id.categories) {
                        nav.navigate(CategoriesFragmentDirections.showPlaces(category.id))
                    }
                }
            }
        }
    }
}
