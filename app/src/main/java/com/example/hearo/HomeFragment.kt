package com.example.hearo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.hearo.R
import com.example.hearo.SoundItem
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.slider.Slider
import com.google.android.material.button.MaterialButton


class HomeFragment : Fragment() {

    private lateinit var micButton: ImageButton
    private lateinit var emergencyButton: MaterialButton
    private lateinit var sensitivityButton: MaterialButton
    private lateinit var recyclerView: RecyclerView

    private var isListening = false
    private var isEmergency = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        micButton = view.findViewById(R.id.btn_mic)
        emergencyButton = view.findViewById(R.id.btn_emergency)
        sensitivityButton = view.findViewById(R.id.btn_sensitivity)
        recyclerView = view.findViewById(R.id.recyclerViewSounds)

        // ✅ RecyclerView 설정
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = SoundAdapter(createDummySounds())

        // 🎤 마이크 버튼 클릭 시 토글
        micButton.setOnClickListener {
            isListening = !isListening
            if (isListening) {
                micButton.setImageResource(R.drawable.ic_mic)
                Toast.makeText(requireContext(), "소리 인식 시작!", Toast.LENGTH_SHORT).show()
            } else {
                micButton.setImageResource(R.drawable.ic_mic)
                Toast.makeText(requireContext(), "소리 인식 중지", Toast.LENGTH_SHORT).show()
            }
        }

        // ⚡ 긴급모드 버튼 클릭 시 색상 토글
        emergencyButton.setOnClickListener {
            isEmergency = !isEmergency
            if (isEmergency) {
                emergencyButton.setTextColor(resources.getColor(R.color.white))
                emergencyButton.setBackgroundColor(resources.getColor(R.color.orange))
                emergencyButton.text = "긴급모드 ON"
            } else {
                emergencyButton.setTextColor(resources.getColor(R.color.orange))
                emergencyButton.setBackgroundColor(resources.getColor(R.color.white_translucent))
                emergencyButton.text = "긴급모드"
            }
        }

        // 🎚 감도조절 BottomSheet
        sensitivityButton.setOnClickListener {
            val bottomSheet = BottomSheetDialog(requireContext())
            val sheetView = layoutInflater.inflate(R.layout.bottomsheet_sensitivity, null)
            bottomSheet.setContentView(sheetView)

            val slider = sheetView.findViewById<Slider>(R.id.sliderSensitivity)
            slider.addOnChangeListener { _, value, _ ->
                Toast.makeText(requireContext(), "감도: ${value.toInt()}%", Toast.LENGTH_SHORT).show()
            }

            bottomSheet.show()
        }

        return view
    }

    // ✅ 더미 데이터 (나중에 API 연결로 교체 가능)
    private fun createDummySounds(): List<SoundItem> {
        return listOf(
            SoundItem(
                id = 1,
                title = "화재 경보",
                accuracy = "정확도 95%",
                time = "방금 전",
                color = R.drawable.bg_icon_circle_red
            ),
            SoundItem(
                id = 2,
                title = "자동차 경적",
                accuracy = "정확도 87%",
                time = "2분 전",
                color = R.drawable.bg_icon_circle_yellow
            ),
            SoundItem(
                id = 3,
                title = "아기 울음소리",
                accuracy = "정확도 92%",
                time = "5분 전",
                color = R.drawable.bg_icon_circle_orange
            )
        )
    }
}