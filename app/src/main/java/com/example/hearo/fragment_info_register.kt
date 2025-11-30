package com.example.hearo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment

class InfoRegisterFragment : Fragment() {

    private lateinit var etNickname: EditText
    private lateinit var btnMale: TextView
    private lateinit var btnFemale: TextView
    private lateinit var spYear: Spinner
    private lateinit var spMonth: Spinner
    private lateinit var spDay: Spinner

    private lateinit var job1: TextView
    private lateinit var job2: TextView
    private lateinit var job3: TextView

    private lateinit var btnNext: Button

    private var selectedGender = ""
    private var selectedJob = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        return inflater.inflate(R.layout.fragment_info_register, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // View 연결
        etNickname = view.findViewById(R.id.etNickname)
        btnMale = view.findViewById(R.id.btnMale)
        btnFemale = view.findViewById(R.id.btnFemale)

        spYear = view.findViewById(R.id.spYear)
        spMonth = view.findViewById(R.id.spMonth)
        spDay = view.findViewById(R.id.spDay)

        job1 = view.findViewById(R.id.job1)
        job2 = view.findViewById(R.id.job2)
        job3 = view.findViewById(R.id.job3)

        btnNext = view.findViewById(R.id.btnNext)

        setupGenderButtons()
        setupJobButtons()
        setupBirthdaySpinners()

        btnNext.setOnClickListener {
            if (validateInput()) {
                // 다음 화면 이동
                (activity as SignupActivity).moveToNext(KeywordSelectFragment())
            }
        }
    }

    // 입력 검증
    private fun validateInput(): Boolean {
        if (etNickname.text.isEmpty()) {
            Toast.makeText(requireContext(), "닉네임을 입력해주세요", Toast.LENGTH_SHORT).show()
            return false
        }

        if (selectedGender.isEmpty()) {
            Toast.makeText(requireContext(), "성별을 선택해주세요", Toast.LENGTH_SHORT).show()
            return false
        }

        if (selectedJob.isEmpty()) {
            Toast.makeText(requireContext(), "직업을 선택해주세요", Toast.LENGTH_SHORT).show()
            return false
        }

        return true
    }

    // 성별 선택 버튼 UI + 로직
    private fun setupGenderButtons() {
        btnMale.setOnClickListener {
            selectedGender = "남성"
            btnMale.setBackgroundResource(R.drawable.bg_searchbar)
            btnFemale.setBackgroundResource(R.drawable.bg_searchbar)
        }

        btnFemale.setOnClickListener {
            selectedGender = "여성"
            btnFemale.setBackgroundResource(R.drawable.bg_searchbar)
            btnMale.setBackgroundResource(R.drawable.bg_searchbar)
        }
    }

    // 직업 선택 버튼
    private fun setupJobButtons() {
        job1.setOnClickListener {
            selectJobButton(job1, "코다")
        }
        job2.setOnClickListener {
            selectJobButton(job2, "청각장애인")
        }
        job3.setOnClickListener {
            selectJobButton(job3, "사회복지사")
        }
    }

    private fun selectJobButton(selected: TextView, job: String) {
        job1.setBackgroundResource(R.drawable.bg_searchbar)
        job2.setBackgroundResource(R.drawable.bg_searchbar)
        job3.setBackgroundResource(R.drawable.bg_searchbar)

        selected.setBackgroundResource(R.drawable.bg_searchbar)

        selectedJob = job
    }

    // 스피너 기본값 세팅
    private fun setupBirthdaySpinners() {
        val years = (1950..2024).map { it.toString() }
        val months = (1..12).map { String.format("%02d", it) }
        val days = (1..31).map { String.format("%02d", it) }

        spYear.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, years)
        spMonth.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, months)
        spDay.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, days)

        // 기본값 설정
        spYear.setSelection(years.indexOf("2000"))
        spMonth.setSelection(0)
        spDay.setSelection(0)
    }
}
