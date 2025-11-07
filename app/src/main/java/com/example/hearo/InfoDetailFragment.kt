package com.example.hearo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.hearo.databinding.FragmentInfoDetailBinding

class InfoDetailFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_info_detail, container, false)

        val titleView: TextView = view.findViewById(R.id.tvDetailTitle)
        val descView: TextView = view.findViewById(R.id.tvDetailDescription)

        val title = arguments?.getString("title") ?: "제목 없음"
        val desc = arguments?.getString("desc") ?: "설명 없음"

        titleView.text = title
        descView.text = desc

        val btnBack = view.findViewById<ImageView>(R.id.btnBack)
        btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        return view
    }
}
