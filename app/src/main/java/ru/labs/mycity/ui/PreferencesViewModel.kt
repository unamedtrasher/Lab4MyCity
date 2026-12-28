package ru.labs.mycity.ui

import android.app.Application
import androidx.fragment.app.Fragment
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import ru.labs.mycity.data.UserPreferences

class PreferencesViewModel(app: Application) : AndroidViewModel(app) {
    private val preferences = UserPreferences(app)
    val favorites = preferences.favorites
    var night: Boolean by preferences::night

    fun toggle(id: String) {
        viewModelScope.launch { preferences.toggle(id) }
    }
}

fun Fragment.observeFavorites(model: PreferencesViewModel, render: (Set<String>) -> Unit) {
    viewLifecycleOwner.lifecycleScope.launch {
        viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            model.favorites.collect { render(it) }
        }
    }
}
