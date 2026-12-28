package ru.labs.mycity.ui

import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding

class CityHolder<B : ViewBinding>(val binding: B) : RecyclerView.ViewHolder(binding.root)
