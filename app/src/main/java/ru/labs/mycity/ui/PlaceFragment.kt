package ru.labs.mycity.ui

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.navArgs
import ru.labs.mycity.R
import ru.labs.mycity.databinding.FragmentSectionBinding

class PlaceFragment : SectionFragment() {
    private val args: PlaceFragmentArgs by navArgs()
    private val preferences: PreferencesViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val place = model.place(args.categoryId, args.placeId)
        with(FragmentSectionBinding.bind(view)) {
            if (place == null) {
                heading.setText(R.string.unavailable)
                return
            }
            place.photo?.let {
                cover.setImageResource(it)
                cover.isVisible = true
                credit(it)
            }
            val category = model.category(place)
            tag.isVisible = true
            tag.setText(category.name)
            heading.setText(place.name)
            address.isVisible = true
            address.setText(place.address)
            address.setCompoundDrawablesRelativeWithIntrinsicBounds(category.icon, 0, 0, 0)
            summary.setText(place.description)
            observeFavorites(preferences) { ids ->
                save.setText(if (place.id in ids) R.string.remove_saved else R.string.add_saved)
                save.isVisible = true
            }
            save.setOnClickListener { preferences.toggle(place.id) }
            source.isVisible = true
            source.setOnClickListener {
                try {
                    startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(getString(place.source))))
                } catch (_: ActivityNotFoundException) {
                    Toast.makeText(requireContext(), R.string.no_browser, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
