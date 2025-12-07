package com.example.hearo2.signup

import java.io.Serializable

data class UserSignUpData(
    var name: String = "",
    var email: String = "",
    var password: String = "",
    var keywords: MutableList<String> = mutableListOf()
) : Serializable