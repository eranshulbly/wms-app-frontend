package com.warehub.wms.feature.auth.data.remote.api

import com.warehub.wms.feature.auth.data.remote.dto.LoginRequest
import com.warehub.wms.feature.auth.data.remote.dto.LoginResponse
import com.warehub.wms.feature.auth.data.remote.dto.RegisterRequest
import com.warehub.wms.feature.auth.data.remote.dto.RegisterResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("users/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @POST("users/register")
    suspend fun register(@Body request: RegisterRequest): Response<RegisterResponse>

    @POST("users/logout")
    suspend fun logout(): Response<Unit>
}
