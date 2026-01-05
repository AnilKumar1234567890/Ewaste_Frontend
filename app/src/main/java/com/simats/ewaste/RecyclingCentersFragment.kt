package com.simats.ewaste

import android.Manifest
import android.content.ActivityNotFoundException
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.widget.SearchView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import org.json.JSONException

class RecyclingCentersFragment : Fragment() {

    private lateinit var searchView: SearchView
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: RecyclingCenterAdapter
    private val allCenters = mutableListOf<RecyclingCenter>()

    private val requestPermissionLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted: Boolean ->
        if (isGranted) {
            fetchRecyclingCenters()
        } else {
            Toast.makeText(requireContext(), "Location permission is required to find nearby centers", Toast.LENGTH_LONG).show()
            fetchRecyclingCenters() // Fetch without location if permission denied
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_recycling_centers, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        searchView = view.findViewById(R.id.search_view)
        recyclerView = view.findViewById(R.id.recycling_centers_list)

        adapter = RecyclingCenterAdapter(allCenters)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        adapter.onItemClick = {
            val gmmIntentUri = Uri.parse("geo:${it.latitude},${it.longitude}?q=${Uri.encode(it.name)}")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps")

            try {
                startActivity(mapIntent)
            } catch (e: ActivityNotFoundException) {
                val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/maps/search/?api=1&query=${Uri.encode(it.name)}"))
                startActivity(webIntent)
            }
        }

        requestLocationPermission()

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filter(newText)
                return true
            }
        })
    }

    private fun requestLocationPermission() {
        when {
            ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED -> {
                fetchRecyclingCenters()
            }
            else -> {
                requestPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
            }
        }
    }

    private fun fetchRecyclingCenters() {
        val url = "https://321zsr5b-80.inc1.devtunnels.ms/repo/E-Waste-Frontend/get_recycling_centers.php"

        val request = JsonObjectRequest(Request.Method.GET, url, null,
            { response ->
                try {
                    allCenters.clear()
                    val data = response.getJSONArray("data")
                    for (i in 0 until data.length()) {
                        val centerObject = data.getJSONObject(i)
                        val center = RecyclingCenter(
                            id = centerObject.getInt("id"),
                            name = centerObject.getString("name"),
                            address = centerObject.getString("address"),
                            price = centerObject.getString("price"),
                            rating = centerObject.getDouble("rating"),
                            distanceKm = if(centerObject.has("distance_km") && !centerObject.isNull("distance_km")) centerObject.getDouble("distance_km") else null,
                            authorized = centerObject.getBoolean("authorized"),
                            latitude = centerObject.getDouble("latitude"),
                            longitude = centerObject.getDouble("longitude")
                        )
                        allCenters.add(center)
                    }
                    adapter.updateData(allCenters)
                } catch (e: JSONException) {
                    e.printStackTrace()
                }
            },
            { error ->
                error.printStackTrace()
            })

        Volley.newRequestQueue(requireContext()).add(request)
    }

    private fun filter(text: String?) {
        val filteredList = mutableListOf<RecyclingCenter>()
        if (text.isNullOrEmpty()) {
            filteredList.addAll(allCenters)
        } else {
            for (center in allCenters) {
                if (center.name.contains(text, ignoreCase = true)) {
                    filteredList.add(center)
                }
            }
        }
        adapter.updateData(filteredList)
    }
}