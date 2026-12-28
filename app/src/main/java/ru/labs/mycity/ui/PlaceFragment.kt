package ru.labs.mycity.ui

import android.os.Bundle
import android.view.View
import androidx.navigation.fragment.navArgs
import ru.labs.mycity.R
import ru.labs.mycity.databinding.FragmentSectionBinding

class PlaceFragment : SectionFragment() {
    private val args: PlaceFragmentArgs by navArgs()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val place = model.place(args.categoryId, args.placeId)
        with(FragmentSectionBinding.bind(view)) {
            if (place == null) {
                showText(null, getString(R.string.unavailable))
                return
            }
            showText(getString(place.name), getString(place.address))
            showCatalogButton()
        }
    }
}
