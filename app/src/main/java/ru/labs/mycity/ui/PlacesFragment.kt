package ru.labs.mycity.ui

import android.os.Bundle
import android.view.View
import androidx.navigation.fragment.navArgs
import ru.labs.mycity.R
import ru.labs.mycity.databinding.FragmentListBinding

class PlacesFragment : PlaceListFragment() {
    private val args: PlacesFragmentArgs by navArgs()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val category = model.categories.find { it.id == args.categoryId }
        FragmentListBinding.bind(view).display(
            model.places(args.categoryId),
            category?.name ?: R.string.unavailable,
            R.id.places
        ) { categoryId, id -> PlacesFragmentDirections.showPlace(categoryId, id) }
    }
}
