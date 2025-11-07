package com.example.hearo

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.hearo.R
import com.example.hearo.DictionaryItem
import java.util.Locale

class DictionaryAdapter(
    private val originalList: List<DictionaryItem>,
    private val onItemClick: (DictionaryItem) -> Unit
) : RecyclerView.Adapter<DictionaryAdapter.ViewHolder>() {

    private var filteredList: MutableList<DictionaryItem> = originalList.toMutableList()

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitle: TextView = view.findViewById(R.id.tvWordTitle)
        val tvDesc: TextView = view.findViewById(R.id.tvWordDescription)
        val tvLevel: TextView = view.findViewById(R.id.tvWordLevel)
        val tvAccuracy: TextView = view.findViewById(R.id.tvAccuracy)
        val tvPronounce: TextView = view.findViewById(R.id.tvPronounce)
        val btnFavorite: ImageView = view.findViewById(R.id.btnFavorite)

        init {
            view.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(filteredList[position])
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_dictionary_word, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = filteredList[position]
        holder.tvTitle.text = item.title
        holder.tvDesc.text = item.description
        holder.tvLevel.text = item.level
        holder.tvAccuracy.text = item.accuracy
        holder.tvPronounce.text = item.pronounce
    }

    override fun getItemCount(): Int = filteredList.size

    // ✅ 검색어 필터링 함수
    fun filter(query: String) {
        val lowerQuery = query.lowercase(Locale.getDefault())
        filteredList = if (lowerQuery.isEmpty()) {
            originalList.toMutableList()
        } else {
            originalList.filter {
                it.title.lowercase(Locale.getDefault()).contains(lowerQuery) ||
                        it.description.lowercase(Locale.getDefault()).contains(lowerQuery)
            }.toMutableList()
        }
        notifyDataSetChanged()
    }
}
