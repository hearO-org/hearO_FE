package com.example.hearo2.signup

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.hearo2.databinding.ActivitySignupInfoBinding

class SignUpInfoActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignupInfoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupInfoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        initListener()
    }

    private fun initListener() {

        binding.btnStart.setOnClickListener {

            val name = binding.etName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val pwd = binding.etPassword.text.toString()
            val pwdCheck = binding.etPasswordCheck.text.toString()

            val isValid = validateInput(name, email, pwd, pwdCheck)

            if (isValid) {
                val user = UserSignUpData(
                    name = name,
                    email = email,
                    password = pwd
                )

                val intent = Intent(this, SignUpTermsActivity::class.java)
                intent.putExtra("userData", user)
                startActivity(intent)
            }
        }
    }

    private fun validateInput(
        name: String,
        email: String,
        pwd: String,
        pwdCheck: String
    ): Boolean {

        if (name.isEmpty()) {
            showToast("이름을 입력해주세요.")
            return false
        }

        if (email.isEmpty()) {
            showToast("이메일을 입력해주세요.")
            return false
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            showToast("올바른 이메일 형식이 아닙니다.")
            return false
        }

        if (pwd.isEmpty() || pwdCheck.isEmpty()) {
            showToast("비밀번호를 입력해주세요.")
            return false
        }

        if (pwd != pwdCheck) {
            showToast("비밀번호가 일치하지 않습니다.")
            return false
        }

        return true
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
