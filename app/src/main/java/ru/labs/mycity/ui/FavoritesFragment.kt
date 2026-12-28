package ru.labs.mycity.ui

import android.os.Bundle
import android.view.View
import ru.labs.mycity.R
import ru.labs.mycity.databinding.FragmentSectionBinding

class FavoritesFragment : SectionFragment() {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        with(FragmentSectionBinding.bind(view)) {
            showText(null, getString(R.string.favorites_intro))
            showCatalogButton()
        }
    }
}
