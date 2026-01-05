package com.simats.ewaste

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar

class AdminDashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_dashboard)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        toolbar.setNavigationOnClickListener { finish() }

        setupDashboard()
    }

    private fun setupDashboard() {
        // Stats
        setupStat(findViewById(R.id.stat_users), R.drawable.ic_profile, "Total Users", "12,450")
        setupStat(findViewById(R.id.stat_pickups), R.drawable.ic_pickup, "Total Pickups", "845")
        setupStat(findViewById(R.id.stat_sold), R.drawable.ic_recyclear, "E-Waste Sold", "45.2 Tons")
        setupStat(findViewById(R.id.stat_payments), R.drawable.ic_admin_price, "Total Payments", "$124,500")

        // Quick Actions
        setupAction(findViewById(R.id.action_manage_centers), R.drawable.ic_admin_manage, "Manage Centers")
        setupAction(findViewById(R.id.action_price_rates), R.drawable.ic_admin_price, "Price Rates")
        setupAction(findViewById(R.id.action_sell_requests), R.drawable.ic_admin_requests, "Sell Requests")
        setupAction(findViewById(R.id.action_reports), R.drawable.ic_admin_reports, "Reports")
    }

    private fun setupStat(view: View, iconRes: Int, title: String, value: String) {
        view.findViewById<ImageView>(R.id.stat_icon).setImageResource(iconRes)
        view.findViewById<TextView>(R.id.stat_title).text = title
        view.findViewById<TextView>(R.id.stat_value).text = value
    }

    private fun setupAction(view: View, iconRes: Int, text: String) {
        view.findViewById<ImageView>(R.id.action_icon).setImageResource(iconRes)
        view.findViewById<TextView>(R.id.action_text).text = text
    }
}
