package com.example.hearo

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class DictionaryFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: DictionaryAdapter
    private lateinit var etSearch: EditText

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_dictionary, container, false)

        recyclerView = view.findViewById(R.id.recyclerViewDictionary)
        etSearch = view.findViewById(R.id.et_search)

        // ✅ 더미 데이터
        val dummyData = listOf(
            DictionaryItem(1, "안녕하세요", "두 손을 가슴 앞에서 모아 살짝 숙이며 인사", "초급", "95%", "an-nyeong-ha-se-yo"),
            DictionaryItem(2, "감사합니다", "한 손을 가슴 앞에서 가볍게 숙이며 인사", "중급", "90%", "gam-sa-ham-ni-da"),
            DictionaryItem(3, "사랑해요", "양손으로 하트를 만들며 표현", "초급", "97%", "sa-rang-hae-yo"),
            DictionaryItem(4, "안녕히 가세요", "손을 흔들며 인사하는 동작", "초급", "94%", "an-nyeong-hi-ga-se-yo")
        )

        // ✅ 리사이클러뷰 어댑터 설정 (클릭 시 상세보기로 이동)
        adapter = DictionaryAdapter(dummyData) { item ->
            val bundle = Bundle().apply {
                putString("wordTitle", item.title)
                putString("wordDesc", item.description)
                putString("wordLevel", item.level)
                putString("wordAccuracy", item.accuracy)
                putString("wordPronounce", item.pronounce)
            }

            // ✅ nav_graph.xml 안의 액션 ID와 정확히 일치해야 함
            findNavController().navigate(R.id.action_dictionaryFragment_to_dictionaryDetailFragment, bundle)
        }

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        // 🔍 검색 필터
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                adapter.filter(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        return view
    }
}
