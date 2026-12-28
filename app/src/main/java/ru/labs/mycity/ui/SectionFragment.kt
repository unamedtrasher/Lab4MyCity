package ru.labs.mycity.ui

import android.text.method.LinkMovementMethod
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import ru.labs.mycity.R
import ru.labs.mycity.databinding.CreditBinding
import ru.labs.mycity.databinding.FragmentSectionBinding

abstract class SectionFragment : Fragment(R.layout.fragment_section) {
    protected val model: CityViewModel by activityViewModels()

    protected fun FragmentSectionBinding.credit(photo: Int, label: Int? = null) {
        val author = when (photo) {
            R.drawable.photo_pond -> R.string.credit_pond
            R.drawable.photo_church -> R.string.credit_church
            R.drawable.photo_park -> R.string.credit_park
            R.drawable.photo_ars -> R.string.credit_ars
            R.drawable.photo_food -> R.string.credit_food
            R.drawable.photo_theatre -> R.string.credit_theatre
            else -> return
        }
        val link = CreditBinding.inflate(layoutInflater, entries, true).root
        if (label != null) link.append(getString(label) + "\n")
        link.append(getText(author))
        link.movementMethod = LinkMovementMethod.getInstance()
    }
}
