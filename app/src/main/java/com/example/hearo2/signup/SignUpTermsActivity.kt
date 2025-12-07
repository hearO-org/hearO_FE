package com.example.hearo2.signup

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.hearo2.databinding.ActivitySignupTermsBinding

class SignUpTermsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignupTermsBinding
    private var userData: UserSignUpData? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupTermsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 이전 화면에서 전달받은 데이터
        userData = intent.getSerializableExtra("userData") as? UserSignUpData

        initListeners()
    }

    private fun initListeners() {

        // 전체 동의
        binding.chkAll.setOnClickListener {
            val checked = binding.chkAll.isChecked
            binding.chkTerms.isChecked = checked
            binding.chkPrivacy.isChecked = checked
            updateButtonState()
        }

        // 개별 체크
        binding.chkTerms.setOnClickListener {
            syncAllCheckbox()
            updateButtonState()
        }

        binding.chkPrivacy.setOnClickListener {
            syncAllCheckbox()
            updateButtonState()
        }

        // 다음 버튼
        binding.btnNext.setOnClickListener {
            if (isAllAgreed()) {
                val intent = Intent(this, SignUpKeywordActivity::class.java)
                intent.putExtra("userData", userData)
                startActivity(intent)
            }
        }
    }

    private fun syncAllCheckbox() {
        binding.chkAll.isChecked =
            binding.chkTerms.isChecked && binding.chkPrivacy.isChecked
    }

    private fun isAllAgreed(): Boolean {
        return binding.chkTerms.isChecked && binding.chkPrivacy.isChecked
    }

    private fun updateButtonState() {
        val enabled = isAllAgreed()
        binding.btnNext.isEnabled = enabled

        if (enabled) {
            binding.btnNext.setBackgroundColor(0xFF8E71F2.toInt())
        } else {
            binding.btnNext.setBackgroundColor(0xFFDDDDDD.toInt())
        }
    }
}