package com.example.birdwatchingapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var bottomNavigation: BottomNavigationView
    private lateinit var fabAddTrip: FloatingActionButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        bottomNavigation = findViewById(R.id.bottomNavigation)
        fabAddTrip = findViewById(R.id.fabAddTrip)

        // Set default selection
        bottomNavigation.selectedItemId = R.id.navigation_trips

        // Bottom Navigation Click Listener
        bottomNavigation.setOnItemSelectedListener { item ->
            when(item.itemId) {
                R.id.navigation_trips -> {
                    // Already on trips screen
                    Toast.makeText(this, "Trips", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.navigation_birds -> {
                    // Navigate to birds screen (will implement later)
                    Toast.makeText(this, "Birds - Coming Soon", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.navigation_sync -> {
                    // Navigate to sync screen (will implement later)
                    Toast.makeText(this, "Sync - Coming Soon", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }

        // FAB Click Listener
        fabAddTrip.setOnClickListener {
            // Will navigate to Add Trip screen later
            Toast.makeText(this, "Add Trip - Coming Soon", Toast.LENGTH_SHORT).show()
        }
    }
}