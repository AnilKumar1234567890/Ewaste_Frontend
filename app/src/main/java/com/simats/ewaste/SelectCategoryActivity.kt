package com.simats.ewaste

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import com.google.android.material.appbar.MaterialToolbar

class SelectCategoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_select_category)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        toolbar.setNavigationOnClickListener { finish() }

        setupCategories()
    }

    private fun setupCategories() {
        // Mobile Phones
        val phonesCategory = findViewById<View>(R.id.category_phones)
        setupCategory(
            view = phonesCategory,
            iconRes = R.drawable.ic_category_phone,
            text = "Mobile Phones",
            colorRes = R.color.light_blue_700,
            backgroundRes = R.color.light_blue_50
        )

        // Laptops & PCs
        val laptopsCategory = findViewById<View>(R.id.category_laptops)
        setupCategory(
            view = laptopsCategory,
            iconRes = R.drawable.ic_category_laptop,
            text = "Laptops & PCs",
            colorRes = R.color.purple_700,
            backgroundRes = R.color.purple_50
        )

        // Batteries
        val batteriesCategory = findViewById<View>(R.id.category_batteries)
        setupCategory(
            view = batteriesCategory,
            iconRes = R.drawable.ic_category_battery,
            text = "Batteries",
            colorRes = R.color.light_green_700,
            backgroundRes = R.color.light_green_50
        )

        // Chargers
        val chargersCategory = findViewById<View>(R.id.category_chargers)
        setupCategory(
            view = chargersCategory,
            iconRes = R.drawable.ic_category_charger,
            text = "Chargers",
            colorRes = R.color.orange_700,
            backgroundRes = R.color.orange_50
        )

        // TVs & Appliances
        val tvsCategory = findViewById<View>(R.id.category_tvs)
        setupCategory(
            view = tvsCategory,
            iconRes = R.drawable.ic_category_tv,
            text = "TVs & Appliances",
            colorRes = R.color.red_700, // You will need to add red_700 to your colors.xml
            backgroundRes = R.color.red_50 // You will need to add red_50 to your colors.xml
        )
    }

    private fun setupCategory(view: View, iconRes: Int, text: String, colorRes: Int, backgroundRes: Int) {
        val cardView = view as CardView
        val icon = view.findViewById<ImageView>(R.id.category_icon)
        val textView = view.findViewById<TextView>(R.id.category_name)

        cardView.setCardBackgroundColor(ContextCompat.getColor(this, backgroundRes))
        icon.setImageResource(iconRes)
        icon.setColorFilter(ContextCompat.getColor(this, colorRes))
        textView.text = text
        textView.setTextColor(ContextCompat.getColor(this, colorRes))
    }
}
