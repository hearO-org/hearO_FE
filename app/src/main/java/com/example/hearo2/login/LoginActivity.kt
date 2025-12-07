package com.example.hearo2.login

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.hearo2.databinding.ActivityLoginBinding
import android.content.Intent
import android.widget.Toast
import com.example.hearo2.signup.SignUpInfoActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 🔸 카카오 로그인 (추후 연결)
        binding.btnKakaoLogin.setOnClickListener {
            Toast.makeText(this, "카카오 로그인 준비 중", Toast.LENGTH_SHORT).show()
        }

        // 🔸 일반 로그인 화면 이동
        binding.btnEmailLogin.setOnClickListener {
            startActivity(Intent(this, LoginEmailActivity::class.java))
        }

        // 🔸 회원가입 화면으로 이동
        binding.tvGoSignup.setOnClickListener {
            startActivity(Intent(this, SignUpInfoActivity::class.java))
        }
    }
}
