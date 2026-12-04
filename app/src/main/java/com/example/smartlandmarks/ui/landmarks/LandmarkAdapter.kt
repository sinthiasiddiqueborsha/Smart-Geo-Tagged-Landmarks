package com.example.smartlandmarks.ui.landmarks

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.smartlandmarks.R
import com.example.smartlandmarks.data.model.Landmark

class LandmarkAdapter(
    private var landmarks: List<Landmark>,
    private val onClick: (Landmark) -> Unit
) : RecyclerView.Adapter<LandmarkAdapter.LandmarkViewHolder>() {

    class LandmarkViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivLandmark: ImageView = view.findViewById(R.id.iv_landmark)
        val tvTitle: TextView = view.findViewById(R.id.tv_title)
        val tvScore: TextView = view.findViewById(R.id.tv_score)
        val tvVisits: TextView = view.findViewById(R.id.tv_visits)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LandmarkViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_landmark, parent, false)
        return LandmarkViewHolder(view)
    }

    override fun onBindViewHolder(holder: LandmarkViewHolder, position: Int) {
        val landmark = landmarks[position]
        holder.tvTitle.text = landmark.title
        holder.tvScore.text = "Score: ${landmark.score}"
        holder.tvVisits.text = "Visits: ${landmark.visitCount} | Avg Dist: ${landmark.avgDistance ?: "N/A"}"

        if (!landmark.image.isNullOrEmpty()) {
            Glide.with(holder.itemView.context)
                .load(landmark.image)
                .centerCrop()
                .into(holder.ivLandmark)
        } else {
            holder.ivLandmark.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        holder.itemView.setOnClickListener { onClick(landmark) }
    }

    override fun getItemCount(): Int = landmarks.size

    fun updateList(newList: List<Landmark>) {
        landmarks = newList
        notifyDataSetChanged()
    }
}
