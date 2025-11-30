package com.example.hearo

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val btnKakao = findViewById<ImageButton>(R.id.btnKakaoLogin)
        val tvSignup = findViewById<TextView>(R.id.tvGoSignup)

        // ⭐ 카카오 로그인 버튼
        btnKakao.setOnClickListener {
            val kakaoAuthUrl = "http://15.165.159.109:8080/oauth2/authorization/kakao"
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(kakaoAuthUrl)))
        }

        // ⭐ 회원가입
        tvSignup.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
        }

        // ⭐ 앱이 처음 켜질 때 딥링크 확인
        handleLoginRedirect(intent)
    }

    // ⭐ 카카오 로그인 redirect (딥링크) 처리
    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        handleLoginRedirect(intent)
    }

    private fun handleLoginRedirect(intent: Intent?) {
        val uri = intent?.data ?: return

        if (uri.scheme == "hearo" && uri.host == "login") {

            // 백엔드가 내려주는 모든 값 파싱
            val accessToken = uri.getQueryParameter("token")        // ACCESS 토큰
            val refreshToken = uri.getQueryParameter("refresh")     // REFRESH 토큰
            val tokenType = uri.getQueryParameter("tokenType")      // Bearer
            val expiresIn = uri.getQueryParameter("expiresIn")      // TTL(초)

            if (!accessToken.isNullOrEmpty()) {

                // ⭐ 토큰 저장
                saveTokens(accessToken, refreshToken, tokenType, expiresIn)

                Toast.makeText(this, "로그인 성공!", Toast.LENGTH_SHORT).show()

                // 메인화면 진입
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "토큰을 가져오지 못했습니다.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // ⭐ ACCESS / REFRESH 모두 저장하는 함수
    private fun saveTokens(
        accessToken: String,
        refreshToken: String?,
        tokenType: String?,
        expiresIn: String?
    ) {
        val prefs = getSharedPreferences("auth", MODE_PRIVATE).edit()

        prefs.putString("accessToken", accessToken)

        refreshToken?.let { prefs.putString("refreshToken", it) }
        tokenType?.let { prefs.putString("tokenType", it) }
        expiresIn?.let { prefs.putString("expiresIn", it) }

        prefs.apply()
    }
}
