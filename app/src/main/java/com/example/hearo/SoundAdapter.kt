package com.example.hearo

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SoundAdapter(private val items: List<SoundItem>) :
    RecyclerView.Adapter<SoundAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val iconBg: FrameLayout = view.findViewById(R.id.iconBg)
        val icon: ImageView = view.findViewById(R.id.ivIcon)
        val title: TextView = view.findViewById(R.id.tvSoundTitle)
        val accuracy: TextView = view.findViewById(R.id.tvAccuracy)
        val time: TextView = view.findViewById(R.id.tvTime)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_sound_card, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.title.text = item.title
        holder.accuracy.text = item.accuracy
        holder.time.text = item.time
        holder.iconBg.setBackgroundResource(item.color)

        // 🔥 아이콘 종류별 세팅
        when (item.title) {
            "화재 경보" -> holder.icon.setImageResource(R.drawable.ic_fire)
            "자동차 경적" -> holder.icon.setImageResource(R.drawable.ic_car)
            "아기 울음소리" -> holder.icon.setImageResource(R.drawable.ic_baby)
            else -> holder.icon.setImageResource(R.drawable.ic_fire)
        }
    }

    override fun getItemCount(): Int = items.size
}