package com.simats.ewaste

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.appbar.MaterialToolbar
import org.json.JSONException

class RecyclingCentersActivity : AppCompatActivity() {

    private val TAG = "RecyclingCenters"
    private lateinit var searchView: SearchView
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: RecyclingCenterAdapter
    private val centers = mutableListOf<RecyclingCenter>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recycling_centers)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        toolbar.setNavigationOnClickListener { finish() }

        searchView = findViewById(R.id.search_view)
        recyclerView = findViewById(R.id.recycling_centers_list)

        adapter = RecyclingCenterAdapter(centers)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        fetchRecyclingCenters()

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filter(newText)
                return true
            }
        })

        findViewById<TextView>(R.id.view_map_text).setOnClickListener {
            val intent = Intent(this, MapActivity::class.java)
            intent.putExtra("centers", ArrayList(centers))
            startActivity(intent)
        }
    }

    private fun fetchRecyclingCenters() {
        val url = "https://321zsr5b-80.inc1.devtunnels.ms/repo/E-Waste-Frontend/get_recycling_centers.php"
        Log.d(TAG, "Fetching centers from: $url")

        val request = JsonObjectRequest(Request.Method.GET, url, null,
            { response ->
                Log.d(TAG, "API Response: ${response}")
                try {
                    centers.clear()
                    val data = response.getJSONArray("data")
                    Log.d(TAG, "Found ${data.length()} centers in response.")
                    for (i in 0 until data.length()) {
                        val centerObject = data.getJSONObject(i)
                        val center = RecyclingCenter(
                            id = centerObject.getInt("id"),
                            name = centerObject.getString("name"),
                            address = centerObject.getString("address"),
                            price = centerObject.getString("price"),
                            rating = centerObject.getDouble("rating"),
                            distanceKm = centerObject.optDouble("distance_km"),
                            authorized = centerObject.getBoolean("authorized"),
                            latitude = centerObject.getDouble("latitude"),
                            longitude = centerObject.getDouble("longitude")
                        )
                        centers.add(center)
                    }
                    adapter.updateData(centers)
                    Log.d(TAG, "Adapter updated with ${centers.size} centers.")
                } catch (e: JSONException) {
                    Log.e(TAG, "JSON parsing error: ", e)
                }
            },
            { error ->
                Log.e(TAG, "Volley error: ", error)
            })

        Volley.newRequestQueue(this).add(request)
    }

    private fun filter(text: String?) {
        val filteredList = mutableListOf<RecyclingCenter>()
        if (text.isNullOrEmpty()) {
            filteredList.addAll(centers)
        } else {
            for (center in centers) {
                if (center.name.contains(text, ignoreCase = true)) {
                    filteredList.add(center)
                }
            }
        }
        adapter.updateData(filteredList)
    }
}
