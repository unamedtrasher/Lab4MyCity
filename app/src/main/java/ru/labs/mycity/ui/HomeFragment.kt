package ru.labs.mycity.ui

import android.os.Bundle
import android.text.method.LinkMovementMethod
import android.view.View
import androidx.core.view.isVisible
import ru.labs.mycity.R
import ru.labs.mycity.databinding.FragmentSectionBinding

class HomeFragment : SectionFragment() {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        with(FragmentSectionBinding.bind(view)) {
            cover.isVisible = true
            credit.isVisible = true
            credit.movementMethod = LinkMovementMethod.getInstance()
            showText(
                getString(R.string.choose),
                getString(R.string.total, model.categories.size, model.placeCount)
            )
            showCatalogButton()
        }
    }
}
