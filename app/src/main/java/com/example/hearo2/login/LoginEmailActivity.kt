package com.example.hearo2.login

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.hearo2.databinding.ActivityLoginEmailBinding
import android.content.Intent
import android.widget.Toast
import com.example.hearo2.MainActivity


class LoginEmailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginEmailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginEmailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnDoLogin.setOnClickListener {

            val email = binding.etEmailLogin.text.toString().trim()
            val password = binding.etPasswordLogin.text.toString()

            if (email.isEmpty()) {
                toast("이메일을 입력해주세요")
                return@setOnClickListener
            }

            if (password.isEmpty()) {
                toast("비밀번호를 입력해주세요")
                return@setOnClickListener
            }

            // 서버 로그인 연결 준비
            doLogin(email, password)
        }
    }

    private fun doLogin(email: String, password: String) {
        // TODO: Retrofit 로그인 API 연결
        // 성공했다고 가정:
        saveToken("dummy_token")

        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)

        finish()
    }

    private fun saveToken(token: String) {
        val prefs = getSharedPreferences("user", MODE_PRIVATE)
        prefs.edit().putString("token", token).apply()
    }

    private fun toast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}
