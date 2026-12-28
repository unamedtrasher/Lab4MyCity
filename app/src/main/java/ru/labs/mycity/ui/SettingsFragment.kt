package ru.labs.mycity.ui

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import ru.labs.mycity.MainActivity
import ru.labs.mycity.R
import ru.labs.mycity.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment(R.layout.fragment_settings) {
    private val preferences: PreferencesViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        with(FragmentSettingsBinding.bind(view)) {
            night.isChecked = preferences.night
            night.setOnCheckedChangeListener { _, checked ->
                preferences.night = checked
                (requireActivity() as MainActivity).applyTheme(checked)
            }
            val language = resources.configuration.locales[0].language
            languages.check(if (language == "en") R.id.english else R.id.russian)
            languages.setOnCheckedChangeListener { _, id ->
                val code = if (id == R.id.english) "en" else "ru"
                AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(code))
            }
        }
    }
}
