package com.warehub.wms.feature.auth.presentation.login

data class LoginUiState(
    val email: String           = "",
    val password: String        = "",
    val isPasswordVisible: Boolean = false,
    val isLoading: Boolean      = false,
    val emailError: String?     = null,
    val passwordError: String?  = null,
    val generalError: String?   = null,
)

sealed class LoginEvent {
    data object NavigateToHome   : LoginEvent()
    data object NavigateToSignup : LoginEvent()
}
