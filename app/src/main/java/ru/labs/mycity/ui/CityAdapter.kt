package ru.labs.mycity.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding

class CityAdapter<T, B : ViewBinding>(
    private val items: List<T>,
    private val inflate: (LayoutInflater, ViewGroup, Boolean) -> B,
    private val bind: B.(T) -> Unit
) : RecyclerView.Adapter<CityHolder<B>>() {
    override fun getItemCount() = items.size

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        CityHolder(inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: CityHolder<B>, position: Int) {
        holder.binding.bind(items[position])
    }
}
