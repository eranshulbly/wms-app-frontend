package com.warehub.wms.feature.auth.domain.usecase

import android.util.Patterns
import com.warehub.wms.core.network.NetworkResult
import com.warehub.wms.feature.auth.domain.repository.AuthRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: AuthRepository,
) {
    suspend operator fun invoke(
        firstName: String,
        lastName: String,
        email: String,
        password: String,
        confirmPassword: String,
        station: String,
    ): NetworkResult<String> {
        if (firstName.isBlank())
            return NetworkResult.Error(message = "First name is required")
        if (lastName.isBlank())
            return NetworkResult.Error(message = "Last name is required")

        val trimmedEmail = email.trim()
        if (trimmedEmail.isBlank())
            return NetworkResult.Error(message = "Email is required")
        if (!Patterns.EMAIL_ADDRESS.matcher(trimmedEmail).matches())
            return NetworkResult.Error(message = "Please enter a valid email address")

        if (password.length < 8)
            return NetworkResult.Error(message = "Password must be at least 8 characters")
        if (password.length > 16)
            return NetworkResult.Error(message = "Password must be at most 16 characters")
        if (password != confirmPassword)
            return NetworkResult.Error(message = "Passwords don't match")

        val fullName = "${firstName.trim()} ${lastName.trim()}"
        return repository.register(trimmedEmail, password, fullName, station)
    }
}
