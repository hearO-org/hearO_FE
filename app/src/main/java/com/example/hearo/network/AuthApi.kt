package com.example.hearo.network

import com.example.hearo.network.model.LoginRequest
import com.example.hearo.network.model.LoginResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("/api/v1/auth/login")
    fun login(
        @Body body: LoginRequest
    ): Call<LoginResponse>
}
