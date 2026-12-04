package com.example.smartlandmarks.ui.activity

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.smartlandmarks.R
import com.example.smartlandmarks.data.model.VisitRecord
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class VisitAdapter(private var visits: List<VisitRecord>) : RecyclerView.Adapter<VisitAdapter.VisitViewHolder>() {

    class VisitViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvLandmarkName: TextView = view.findViewById(R.id.tv_landmark_name)
        val tvStatus: TextView = view.findViewById(R.id.tv_status)
        val tvTimestamp: TextView = view.findViewById(R.id.tv_timestamp)
        val tvDistance: TextView = view.findViewById(R.id.tv_distance)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VisitViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_visit_record, parent, false)
        return VisitViewHolder(view)
    }

    override fun onBindViewHolder(holder: VisitViewHolder, position: Int) {
        val visit = visits[position]
        holder.tvLandmarkName.text = visit.landmarkName
        holder.tvStatus.text = visit.status

        when (visit.status.lowercase()) {
            "completed" -> holder.tvStatus.setTextColor(Color.parseColor("#2A9D8F"))
            "pending" -> holder.tvStatus.setTextColor(Color.parseColor("#F4B942"))
            "failed" -> holder.tvStatus.setTextColor(Color.parseColor("#D9534F"))
        }

        val sdf = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
        holder.tvTimestamp.text = sdf.format(Date(visit.visitTimestamp))

        holder.tvDistance.text = if (visit.distance != null) "Distance: ${visit.distance} m" else "Distance: Calculating..."
    }

    override fun getItemCount(): Int = visits.size

    fun updateList(newList: List<VisitRecord>) {
        visits = newList
        notifyDataSetChanged()
    }
}
