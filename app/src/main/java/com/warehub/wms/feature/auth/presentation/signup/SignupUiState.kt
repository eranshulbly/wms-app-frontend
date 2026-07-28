package com.warehub.wms.feature.auth.presentation.signup

data class SignupUiState(
    val firstName: String            = "",
    val lastName: String             = "",
    val email: String                = "",
    val station: String              = "",
    val password: String             = "",
    val confirmPassword: String      = "",
    val isPasswordVisible: Boolean   = false,
    val isConfirmPwVisible: Boolean  = false,
    val isLoading: Boolean           = false,
    // field-level errors
    val firstNameError: String?      = null,
    val lastNameError: String?       = null,
    val emailError: String?          = null,
    val passwordError: String?       = null,
    val confirmPwError: String?      = null,
    // general (network / server) error
    val generalError: String?        = null,
)

sealed class SignupEvent {
    data object NavigateToLogin           : SignupEvent()
    data object NavigateToPendingApproval : SignupEvent()
}
