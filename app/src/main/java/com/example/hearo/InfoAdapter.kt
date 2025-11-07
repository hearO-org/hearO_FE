package com.example.hearo.ui.theme

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.hearo.R

data class InfoItem(
    val title: String,
    val description: String
)

class InfoAdapter(
    private val itemList: List<InfoItem>,
    private val onItemClick: (InfoItem) -> Unit
) : RecyclerView.Adapter<InfoAdapter.InfoViewHolder>() {

    inner class InfoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val btnDetail: TextView = itemView.findViewById(R.id.tvDetail) // 자세히 보기
        val title: TextView = itemView.findViewById(R.id.tvTitle)
        val description: TextView = itemView.findViewById(R.id.tvDescription)
        val ivBookmark: ImageView = itemView.findViewById(R.id.ivBookmark)

        private var isBookmarked = false

        init {
            // 북마크 클릭 이벤트
            ivBookmark.setOnClickListener {
                isBookmarked = !isBookmarked
                if (isBookmarked) {
                    ivBookmark.setColorFilter(
                        ContextCompat.getColor(itemView.context, R.color.hearo_purple)
                    )
                } else {
                    ivBookmark.setColorFilter(
                        ContextCompat.getColor(itemView.context, R.color.gray_light)
                    )
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InfoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_info_card, parent, false)
        return InfoViewHolder(view)
    }

    override fun onBindViewHolder(holder: InfoViewHolder, position: Int) {
        val item = itemList[position]
        holder.title.text = item.title
        holder.description.text = item.description

        // “자세히 보기” 클릭 시
        holder.btnDetail.setOnClickListener {
            onItemClick(item)
        }
    }

    override fun getItemCount() = itemList.size
}
