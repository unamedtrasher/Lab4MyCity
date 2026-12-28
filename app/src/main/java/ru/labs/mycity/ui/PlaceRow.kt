package ru.labs.mycity.ui

import android.widget.ImageView
import ru.labs.mycity.R
import ru.labs.mycity.databinding.RouteRowBinding
import ru.labs.mycity.model.Place

fun RouteRowBinding.show(place: Place, categoryIcon: Int, open: () -> Unit) {
    name.setText(place.name)
    summary.setText(place.summary)
    icon.setImageResource(place.photo ?: categoryIcon)
    icon.setBackgroundResource(R.color.mint)
    icon.scaleType = if (place.photo == null) ImageView.ScaleType.CENTER else ImageView.ScaleType.CENTER_CROP
    root.setOnClickListener { open() }
}
