package com.simats.ewaste

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // --- This is the key fix for the navigation ---
        // Get a reference to the BottomNavigationView in the parent activity
        val bottomNav = activity?.findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // Handle Quick Action clicks
        view.findViewById<View>(R.id.action_identify).setOnClickListener {
            startActivity(Intent(activity, UploadActivity::class.java))
        }

        view.findViewById<View>(R.id.action_centers).setOnClickListener {
            // When centers is clicked, select the 'centers' tab in the bottom nav
            bottomNav?.selectedItemId = R.id.navigation_centers
        }

        view.findViewById<View>(R.id.action_pickup).setOnClickListener {
            startActivity(Intent(activity, SchedulePickupActivity::class.java))
        }

        view.findViewById<View>(R.id.action_profile).setOnClickListener {
            // When profile is clicked, select the 'profile' tab in the bottom nav
            bottomNav?.selectedItemId = R.id.navigation_profile
        }
    }
}