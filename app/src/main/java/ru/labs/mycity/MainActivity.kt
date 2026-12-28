package ru.labs.mycity

import android.os.Bundle
import android.view.MenuItem
import android.view.View
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import ru.labs.mycity.data.UserPreferences
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import androidx.navigation.ui.setupWithNavController
import ru.labs.mycity.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var nav: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        applyTheme(UserPreferences(applicationContext).night)
        super.onCreate(savedInstanceState)
        if (AppCompatDelegate.getApplicationLocales().isEmpty) {
            AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags("ru"))
        }
        WindowCompat.setDecorFitsSystemWindows(window, false)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val safe = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            view.setPadding(safe.left, safe.top, safe.right, safe.bottom)
            WindowInsetsCompat.CONSUMED
        }
        val host = supportFragmentManager.findFragmentById(R.id.nav_host) as NavHostFragment
        nav = host.navController
        configureNavigation()
        configureDrawer(savedInstanceState?.getBoolean(DRAWER_OPEN) == true)
    }

    fun applyTheme(dark: Boolean) {
        delegate.localNightMode = if (dark) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
    }

    private fun configureNavigation() {
        val roots = setOf(R.id.home, R.id.categories, R.id.favorites, R.id.settings, R.id.about)
        val bar = AppBarConfiguration(roots, binding.drawer)
        binding.toolbar.setupWithNavController(nav, bar)
        binding.bottom.setupWithNavController(nav)
        binding.bottom.setOnItemReselectedListener { item ->
            val target = when (item.itemId) {
                R.id.catalog -> R.id.categories
                R.id.favoritesTab -> R.id.favorites
                else -> R.id.home
            }
            if (nav.currentDestination?.id != target) nav.popBackStack(target, false)
        }
        val menuButton = binding.toolbar.menu.add(R.string.open_drawer)
        menuButton.setIcon(R.drawable.ic_menu)
        menuButton.setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS)
        menuButton.setOnMenuItemClickListener {
            binding.drawer.openDrawer(binding.side)
            true
        }
        nav.addOnDestinationChangedListener { _, destination, _ ->
            val id = destination.id
            menuButton.isVisible = id !in roots
            binding.toolbar.setNavigationContentDescription(
                if (id in roots) R.string.open_drawer else R.string.back
            )
            binding.bottom.isVisible = id != R.id.settings && id != R.id.about
            binding.side.setCheckedItem(
                destination.parent?.id?.takeIf { it != R.id.nav_graph } ?: id
            )
        }
    }

    private fun configureDrawer(restoreOpen: Boolean) {
        val closeDrawer = onBackPressedDispatcher.addCallback(this, enabled = false) {
            binding.drawer.closeDrawer(binding.side)
        }
        binding.drawer.addDrawerListener(object : DrawerLayout.SimpleDrawerListener() {
            override fun onDrawerOpened(drawerView: View) {
                closeDrawer.isEnabled = true
            }

            override fun onDrawerClosed(drawerView: View) {
                closeDrawer.isEnabled = false
            }
        })
        binding.side.setNavigationItemSelectedListener { item ->
            val handled = if (item.itemId == R.id.catalog) {
                openCatalog()
                true
            } else {
                nav.currentDestination?.id == item.itemId ||
                    NavigationUI.onNavDestinationSelected(item, nav)
            }
            if (handled) binding.drawer.closeDrawer(binding.side)
            handled
        }
        if (restoreOpen) {
            binding.drawer.openDrawer(binding.side, false)
            closeDrawer.isEnabled = true
        }
    }

    fun openCatalog() {
        NavigationUI.onNavDestinationSelected(binding.bottom.menu.findItem(R.id.catalog), nav)
        if (nav.currentDestination?.id != R.id.categories) nav.popBackStack(R.id.categories, false)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putBoolean(DRAWER_OPEN, binding.drawer.isDrawerOpen(binding.side))
        super.onSaveInstanceState(outState)
    }

    private companion object {
        const val DRAWER_OPEN = "drawer_open"
    }
}
