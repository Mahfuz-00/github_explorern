package com.mahfuz.githubexplorern

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.setupActionBarWithNavController
import dagger.hilt.android.AndroidEntryPoint

/**
 * MainActivity - Hosts NavHostFragment (XML + Fragments)
 * Replaces the default Compose template
 *
 * Purpose:
 * - Set activity_main.xml as layout
 * - Setup Jetpack Navigation
 * - Enable Hilt DI
 */
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Use XML layout (not setContent {})
        setContentView(R.layout.activity_main)

        // Setup navigation with ActionBar
//        val navController = findNavController(R.id.nav_host_fragment)
//        setupActionBarWithNavController(navController)
    }

    // Handle back button in ActionBar
//    override fun onSupportNavigateUp(): Boolean {
//        val navController = findNavController(R.id.nav_host_fragment)
//        return navController.navigateUp() || super.onSupportNavigateUp()
//    }
}