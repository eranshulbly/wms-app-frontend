package com.warehub.wms.feature.auth.domain.repository

import com.warehub.wms.core.network.NetworkResult
import com.warehub.wms.feature.auth.domain.model.User
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(email: String, password: String): NetworkResult<User>
    suspend fun register(email: String, password: String, name: String, station: String): NetworkResult<String>
    suspend fun logout(): NetworkResult<Unit>
    fun getStoredToken(): Flow<String?>
}
