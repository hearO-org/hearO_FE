package com.example.hearo.network.model

data class LoginResponse(
    val accessToken: String,
    val refreshToken: String?
)
