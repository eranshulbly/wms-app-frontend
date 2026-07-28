package com.warehub.wms.feature.auth.data.repository

import com.google.gson.Gson
import com.warehub.wms.core.network.NetworkResult
import com.warehub.wms.core.storage.TokenDataStore
import com.warehub.wms.feature.auth.data.remote.api.AuthApi
import com.warehub.wms.feature.auth.data.remote.dto.ErrorResponse
import com.warehub.wms.feature.auth.data.remote.dto.LoginRequest
import com.warehub.wms.feature.auth.data.remote.dto.RegisterRequest
import com.warehub.wms.feature.auth.domain.model.Permissions
import com.warehub.wms.feature.auth.domain.model.User
import com.warehub.wms.feature.auth.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import retrofit2.Response
import java.io.IOException
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authApi: AuthApi,
    private val tokenDataStore: TokenDataStore,
    private val gson: Gson,
) : AuthRepository {

    override suspend fun login(email: String, password: String): NetworkResult<User> =
        safeCall {
            val response = authApi.login(LoginRequest(email, password))
            if (response.isSuccessful) {
                val body = response.body()!!
                val user = body.user.let { dto ->
                    User(
                        id          = dto.id,
                        name        = dto.name,
                        email       = dto.email,
                        role        = dto.role,
                        warehouseId = dto.warehouseId,
                        permissions = dto.permissions?.let { p ->
                            Permissions(
                                orderStates     = p.orderStates,
                                uploads         = p.uploads,
                                allWarehouses   = p.allWarehouses,
                                ewayBillAdmin   = p.ewayBillAdmin,
                                ewayBillFilling = p.ewayBillFilling,
                                supplySheet     = p.supplySheet,
                            )
                        } ?: Permissions(),
                    )
                }
                tokenDataStore.saveToken(body.token)
                tokenDataStore.saveUserInfo(user.id, user.name, user.email, user.role)
                NetworkResult.Success(user)
            } else {
                NetworkResult.Error(response.code(), parseError(response))
            }
        }

    override suspend fun register(
        email: String,
        password: String,
        name: String,
        station: String,
    ): NetworkResult<String> = safeCall {
        val response = authApi.register(RegisterRequest(email, password, name))
        if (response.isSuccessful) {
            NetworkResult.Success(response.body()?.msg ?: "Account created successfully")
        } else {
            NetworkResult.Error(response.code(), parseError(response))
        }
    }

    override suspend fun logout(): NetworkResult<Unit> {
        return try {
            authApi.logout()
            tokenDataStore.clearAll()
            NetworkResult.Success(Unit)
        } catch (e: Exception) {
            // Always clear local session even if the network call fails
            tokenDataStore.clearAll()
            NetworkResult.Success(Unit)
        }
    }

    override fun getStoredToken(): Flow<String?> = tokenDataStore.getToken()

    // ── Helpers ───────────────────────────────────────────────────────────────

    private suspend fun <T> safeCall(block: suspend () -> NetworkResult<T>): NetworkResult<T> =
        try {
            block()
        } catch (e: IOException) {
            NetworkResult.Error(message = "No internet connection. Please check your network.")
        } catch (e: Exception) {
            NetworkResult.Error(message = e.message ?: "An unexpected error occurred.")
        }

    private fun parseError(response: Response<*>): String =
        try {
            val json = response.errorBody()?.string()
            gson.fromJson(json, ErrorResponse::class.java).msg
        } catch (e: Exception) {
            "Error ${response.code()}: Something went wrong."
        }
}
