package ru.labs.mycity.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import java.io.IOException
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

private val Context.store by preferencesDataStore("city")

class UserPreferences(context: Context) {
    private val store = context.applicationContext.store
    private val key = stringSetPreferencesKey("favorites")
    private val appearance = context.getSharedPreferences("appearance", Context.MODE_PRIVATE)

    val favorites = store.data.catch {
        if (it is IOException) emit(emptyPreferences()) else throw it
    }.map { it[key].orEmpty() }

    suspend fun toggle(id: String) {
        store.edit {
            val current = it[key].orEmpty()
            it[key] = if (id in current) current - id else current + id
        }
    }

    var night: Boolean
        get() = appearance.getBoolean("night", false)
        set(value) = appearance.edit().putBoolean("night", value).apply()
}
