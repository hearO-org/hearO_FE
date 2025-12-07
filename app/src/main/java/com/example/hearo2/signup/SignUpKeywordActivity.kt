package com.example.hearo2.signup

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.hearo2.databinding.ActivitySignupKeywordsBinding
import com.example.hearo2.R


class SignUpKeywordActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignupKeywordsBinding
    private var userData: UserSignUpData? = null

    // 사용자가 선택한 키워드
    private val selectedKeywords = mutableSetOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupKeywordsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        userData = intent.getSerializableExtra("userData") as? UserSignUpData

        setupKeywordButtons()
        setupFinishButton()
    }

    /** 키워드 버튼들 클릭 이벤트 설정 **/
    private fun setupKeywordButtons() {

        // 1~8 키워드 버튼 리스트
        val keywordBtns = listOf(
            binding.btnKeyword1,
            binding.btnKeyword2,
            binding.btnKeyword3,
            binding.btnKeyword4,
            binding.btnKeyword5,
            binding.btnKeyword6,
            binding.btnKeyword7,
            binding.btnKeyword8
        )

        keywordBtns.forEach { btn ->
            btn.setOnClickListener {
                val keyword = btn.text.toString()

                if (selectedKeywords.contains(keyword)) {
                    selectedKeywords.remove(keyword)
                    setUnselectedStyle(btn)
                } else {
                    selectedKeywords.add(keyword)
                    setSelectedStyle(btn)
                }
            }
        }
    }

    /** 완료 버튼 클릭 **/
    private fun setupFinishButton() {
        binding.btnFinish.setOnClickListener {

            userData?.keywords?.clear()
            userData?.keywords?.addAll(selectedKeywords)

            val intent = Intent(this, SignUpCompleteActivity::class.java)
            intent.putExtra("userData", userData)
            startActivity(intent)
        }
    }

    /** 스타일: 선택됨 **/
    private fun setSelectedStyle(btn: android.widget.TextView) {
        btn.setBackgroundResource(R.drawable.keyword_selected)
        btn.setTextColor(0xFFFFFFFF.toInt())
    }

    /** 스타일: 선택 안됨 **/
    private fun setUnselectedStyle(btn: android.widget.TextView) {
        btn.setBackgroundResource(R.drawable.keyword_unselected)
        btn.setTextColor(0xFF888888.toInt())
    }
}
