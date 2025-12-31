package com.simats.ewaste

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip

class RecyclingCenterAdapter(private var centers: List<RecyclingCenter>) : RecyclerView.Adapter<RecyclingCenterAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_recycling_center, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val center = centers[position]
        holder.centerName.text = center.name
        holder.centerAddress.text = center.address
        holder.centerPrice.text = "$${center.price}"
        holder.centerRating.text = center.rating.toString()
        holder.centerDistance.text = center.distanceKm?.let { "$it km" } ?: "N/A"
        holder.authorizedChip.visibility = if (center.authorized) View.VISIBLE else View.GONE
    }

    override fun getItemCount() = centers.size

    fun updateData(newCenters: List<RecyclingCenter>) {
        centers = newCenters
        notifyDataSetChanged()
    }

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val centerName: TextView = view.findViewById(R.id.center_name)
        val centerAddress: TextView = view.findViewById(R.id.center_address)
        val centerPrice: TextView = view.findViewById(R.id.center_price)
        val centerRating: TextView = view.findViewById(R.id.center_rating)
        val centerDistance: TextView = view.findViewById(R.id.center_distance)
        val authorizedChip: Chip = view.findViewById(R.id.authorized_chip)
    }
}
