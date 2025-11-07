package com.example.hearo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class DictionaryDetailFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_dictionary_detail, container, false)

        val tvWordTitle = view.findViewById<TextView>(R.id.tvWordTitle)
        val tvWordDescription = view.findViewById<TextView>(R.id.tvWordDescription)
        val btnBack = view.findViewById<View>(R.id.btn_back)

        val title = arguments?.getString("wordTitle") ?: "단어 없음"
        val description = arguments?.getString("wordDesc") ?: "설명이 없습니다."

        tvWordTitle.text = title
        tvWordDescription.text = description

        btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        return view
    }
}
