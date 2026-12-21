package com.example.campushub

import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.activity.viewModels
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.fragment.app.Fragment
import com.example.campushub.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var toggle: ActionBarDrawerToggle
    private val navViewModel: NavViewModel by viewModels()
    private var currentNavId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Setup Toolbar & Hamburger Toggle
        setSupportActionBar(binding.toolbar)
        toggle = ActionBarDrawerToggle(
            this, binding.drawerLayout, binding.toolbar,
            R.string.navigation_drawer_open, R.string.navigation_drawer_close
        )
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // 2. Drawer clicks update the shared NavViewModel
        binding.navView.setNavigationItemSelectedListener { item ->
            navViewModel.navigateTo(item.itemId)
            binding.drawerLayout.closeDrawer(GravityCompat.START)
            true
        }

        // 3. Observe NavViewModel to swap pages and sync Drawer highlight
        navViewModel.destination.observe(this) { navId ->
            binding.navView.setCheckedItem(navId)
            showPage(navId)
        }

        // 4. Back button closes drawer first before exiting
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    binding.drawerLayout.closeDrawer(GravityCompat.START)
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }

    private fun showPage(navId: Int) {
        if (currentNavId == navId) return
        currentNavId = navId

        val (title, fragment: Fragment) = when (navId) {
            R.id.nav_notes -> "Notes" to NotesFragment()
            R.id.nav_profile -> "Profile" to ProfileFragment.newInstance("Aiman")
            else -> "Courses" to CoursesFragment()
        }

        supportActionBar?.title = title
        supportFragmentManager.beginTransaction()
            .replace(R.id.pageContainer, fragment)
            .commit()
    }
}