package com.example.hearo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils //
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.hearo.R
import com.example.hearo.ui.theme.InfoAdapter
import com.example.hearo.ui.theme.InfoItem

class InfoFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: InfoAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_info, container, false)

        recyclerView = view.findViewById(R.id.recyclerViewInfo)

        val infoList = listOf(
            InfoItem("청각장애인 보조기기 무료 지원", "보청기, 인공와우, FM 시스템 등을 지원받을 수 있습니다."),
            InfoItem("수어통역사 자격증 시험 안내", "시험 일정 및 자격 요건을 확인하세요.")
        )

        adapter = InfoAdapter(infoList) { selectedItem ->
            val bundle = Bundle().apply {
                putString("title", selectedItem.title)
                putString("desc", selectedItem.description)
            }
            findNavController().navigate(R.id.action_infoFragment_to_infoDetailFragment, bundle)
        }

        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // ✅ 변수 이름 수정 + 애니메이션 import 해결
        recyclerView.layoutAnimation =
            AnimationUtils.loadLayoutAnimation(requireContext(), R.anim.layout_fall_down)

        return view
    }
}
