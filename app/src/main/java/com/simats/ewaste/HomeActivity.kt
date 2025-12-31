package com.simats.ewaste

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeActivity : AppCompatActivity() {

    private lateinit var userNameTextView: TextView
    private lateinit var bottomNavigationView: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        userNameTextView = findViewById(R.id.user_name)
        bottomNavigationView = findViewById(R.id.bottom_navigation)

        val name = intent.getStringExtra("name")
        userNameTextView.text = name

        setupQuickActions()

        bottomNavigationView.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.navigation_home -> {
                    // Handle home navigation
                    true
                }
                R.id.navigation_centers -> {
                    val intent = Intent(this, RecyclingCentersActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.navigation_profile -> {
                    // Handle profile navigation
                    true
                }
                R.id.navigation_disposal -> {
                    // Handle disposal navigation
                    true
                }
                else -> false
            }
        }
    }

    private fun setupQuickActions() {
        // Identify E-Waste
        val identifyAction = findViewById<View>(R.id.action_identify)
        setupQuickAction(
            view = identifyAction,
            iconRes = R.drawable.ic_identify,
            text = "Identify E-Waste",
            cardColorRes = R.color.light_blue_50,
            iconAndTextColorRes = R.color.light_blue_700
        )
        identifyAction.setOnClickListener {
            val intent = Intent(this, UploadActivity::class.java)
            startActivity(intent)
        }

        // Recycling Centers
        val centersAction = findViewById<View>(R.id.action_centers)
        setupQuickAction(
            view = centersAction,
            iconRes = R.drawable.ic_centers,
            text = "Recycling Centers",
            cardColorRes = R.color.light_green_50,
            iconAndTextColorRes = R.color.light_green_700
        )
        centersAction.setOnClickListener {
            val intent = Intent(this, RecyclingCentersActivity::class.java)
            startActivity(intent)
        }

        // Schedule Pickup
        val pickupAction = findViewById<View>(R.id.action_pickup)
        setupQuickAction(
            view = pickupAction,
            iconRes = R.drawable.ic_pickup,
            text = "Schedule Pickup",
            cardColorRes = R.color.orange_50,
            iconAndTextColorRes = R.color.orange_700
        )

        // My Profile
        val profileAction = findViewById<View>(R.id.action_profile)
        setupQuickAction(
            view = profileAction,
            iconRes = R.drawable.ic_profile,
            text = "My Profile",
            cardColorRes = R.color.purple_50,
            iconAndTextColorRes = R.color.purple_700
        )
    }

    private fun setupQuickAction(view: View, iconRes: Int, text: String, cardColorRes: Int, iconAndTextColorRes: Int) {
        val cardView = view as CardView
        val icon = view.findViewById<ImageView>(R.id.action_icon)
        val textView = view.findViewById<TextView>(R.id.action_text)

        cardView.setCardBackgroundColor(ContextCompat.getColor(this, cardColorRes))
        icon.setImageResource(iconRes)
        icon.setColorFilter(ContextCompat.getColor(this, iconAndTextColorRes))
        textView.text = text
        textView.setTextColor(ContextCompat.getColor(this, iconAndTextColorRes))
    }
}
