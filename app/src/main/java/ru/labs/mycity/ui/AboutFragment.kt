package ru.labs.mycity.ui

import android.os.Bundle
import android.view.View
import ru.labs.mycity.R
import ru.labs.mycity.databinding.FragmentSectionBinding

class AboutFragment : SectionFragment() {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        with(FragmentSectionBinding.bind(view)) {
            showText(getString(R.string.about_intro), getString(R.string.about_body))
        }
    }
}
