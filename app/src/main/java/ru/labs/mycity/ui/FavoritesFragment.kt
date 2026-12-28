package ru.labs.mycity.ui

import android.os.Bundle
import android.view.View
import androidx.fragment.app.activityViewModels
import ru.labs.mycity.R
import ru.labs.mycity.databinding.FragmentListBinding

class FavoritesFragment : PlaceListFragment() {
    private val preferences: PreferencesViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val binding = FragmentListBinding.bind(view)
        observeFavorites(preferences) { ids ->
            val places = model.saved(ids)
            val title = if (places.isEmpty()) R.string.favorites_intro else null
            binding.display(places, title, R.id.favorites) { category, id ->
                FavoritesFragmentDirections.openSaved(category, id)
            }
        }
    }
}
