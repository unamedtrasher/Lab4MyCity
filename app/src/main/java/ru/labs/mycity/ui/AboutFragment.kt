package ru.labs.mycity.ui

import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import ru.labs.mycity.R
import ru.labs.mycity.databinding.FragmentSectionBinding

class AboutFragment : SectionFragment() {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        with(FragmentSectionBinding.bind(view)) {
            heading.setText(R.string.about_intro)
            summary.setText(R.string.about_body)
            address.isVisible = true
            address.setText(R.string.photos)
            model.categories.forEach { credit(it.cover, it.name) }
            credit(R.drawable.photo_pond, R.string.water_name)
        }
    }
}
