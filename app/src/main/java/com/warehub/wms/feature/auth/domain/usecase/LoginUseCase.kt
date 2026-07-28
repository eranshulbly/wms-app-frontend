package com.warehub.wms.feature.auth.domain.usecase

import android.util.Patterns
import com.warehub.wms.core.network.NetworkResult
import com.warehub.wms.feature.auth.domain.model.User
import com.warehub.wms.feature.auth.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: AuthRepository,
) {
    suspend operator fun invoke(email: String, password: String): NetworkResult<User> {
        val trimmedEmail = email.trim()
        if (trimmedEmail.isBlank())
            return NetworkResult.Error(message = "Email is required")
        if (!Patterns.EMAIL_ADDRESS.matcher(trimmedEmail).matches())
            return NetworkResult.Error(message = "Please enter a valid email address")
        if (password.length < 4)
            return NetworkResult.Error(message = "Password must be at least 4 characters")

        return repository.login(trimmedEmail, password)
    }
}
