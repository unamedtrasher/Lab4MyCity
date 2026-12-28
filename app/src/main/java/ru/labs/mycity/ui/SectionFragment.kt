package ru.labs.mycity.ui

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import ru.labs.mycity.MainActivity
import ru.labs.mycity.R
import ru.labs.mycity.databinding.FragmentSectionBinding
import ru.labs.mycity.databinding.RouteRowBinding

abstract class SectionFragment : Fragment(R.layout.fragment_section) {
    protected val model: CityViewModel by activityViewModels()

    protected fun FragmentSectionBinding.showText(title: String?, text: String?) {
        heading.isVisible = title != null
        heading.text = title
        summary.isVisible = text != null
        summary.text = text
    }

    protected fun FragmentSectionBinding.showCatalogButton() {
        viewCategories.isVisible = true
        viewCategories.setOnClickListener { (requireActivity() as MainActivity).openCatalog() }
    }

    protected fun FragmentSectionBinding.addRoute(
        @StringRes label: Int,
        @DrawableRes icon: Int,
        onClick: () -> Unit
    ) {
        val row = RouteRowBinding.inflate(layoutInflater, entries, false)
        row.name.setText(label)
        row.name.setCompoundDrawablesRelativeWithIntrinsicBounds(icon, 0, 0, 0)
        row.root.setOnClickListener { onClick() }
        entries.addView(row.root)
    }
}
