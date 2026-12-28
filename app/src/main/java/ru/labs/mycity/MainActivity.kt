package ru.labs.mycity

import android.os.Bundle
import android.text.method.LinkMovementMethod
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import ru.labs.mycity.databinding.ActivityMainBinding
import ru.labs.mycity.databinding.CategorySummaryBinding
import ru.labs.mycity.ui.CityViewModel

class MainActivity : AppCompatActivity() {
    private val model: CityViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val safe = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            view.setPadding(safe.left, safe.top, safe.right, safe.bottom)
            insets
        }
        binding.credit.movementMethod = LinkMovementMethod.getInstance()
        binding.total.text = getString(R.string.total, model.categories.size, model.placeCount)
        model.categories.forEach { category ->
            val row = CategorySummaryBinding.inflate(layoutInflater, binding.categories, false)
            row.name.setText(category.name)
            row.name.setCompoundDrawablesRelativeWithIntrinsicBounds(category.icon, 0, 0, 0)
            row.count.text = getString(R.string.count, model.places(category.id).size)
            binding.categories.addView(row.root)
        }
    }
}
