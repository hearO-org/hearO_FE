package com.example.hearo2.signup

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.hearo2.databinding.ActivitySignupCompleteBinding
import com.example.hearo2.MainActivity

class SignUpCompleteActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignupCompleteBinding
    private var userData: UserSignUpData? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupCompleteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        userData = intent.getSerializableExtra("userData") as? UserSignUpData

        setWelcomeMessage()
        goToMainAfterDelay()
    }

    private fun setWelcomeMessage() {
        val username = userData?.name ?: "사용자"
        binding.tvWelcomeMessage.text = "${username}님,\n환영합니다!"
    }

    private fun goToMainAfterDelay() {
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }, 1500) // 1.5초 후 이동
    }

    // 뒤로가기 막기 (회원가입 완료 화면에서 뒤로 못 가게)
    override fun onBackPressed() {
        // 아무것도 하지 않음
    }
}