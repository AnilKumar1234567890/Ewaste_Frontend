package com.simats.ewaste

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar

class ItemDetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_item_details)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        toolbar.setNavigationOnClickListener { finish() }

        val categoryName = intent.getStringExtra("category_name") ?: "Item"

        val titleView = findViewById<TextView>(R.id.item_details_title)
        titleView.text = "Describe your $categoryName"

        val nextButton = findViewById<Button>(R.id.next_button)
        nextButton.setOnClickListener {
            // In a future step, this will navigate to the Upload Photo screen
            Toast.makeText(this, "Next step: Upload Photo", Toast.LENGTH_SHORT).show()
        }
    }
}