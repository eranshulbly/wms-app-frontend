package com.warehub.wms.feature.auth.presentation.signup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.warehub.wms.core.network.NetworkResult
import com.warehub.wms.feature.auth.domain.usecase.RegisterUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignupViewModel @Inject constructor(
    private val registerUseCase: RegisterUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(SignupUiState())
    val uiState: StateFlow<SignupUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<SignupEvent>()
    val events: SharedFlow<SignupEvent> = _events.asSharedFlow()

    fun onFirstNameChanged(v: String) = _uiState.update { it.copy(firstName = v, firstNameError = null, generalError = null) }
    fun onLastNameChanged(v: String)  = _uiState.update { it.copy(lastName  = v, lastNameError  = null, generalError = null) }
    fun onEmailChanged(v: String)     = _uiState.update { it.copy(email     = v, emailError     = null, generalError = null) }
    fun onStationChanged(v: String)   = _uiState.update { it.copy(station   = v) }
    fun onPasswordChanged(v: String)  = _uiState.update { it.copy(password  = v, passwordError  = null, generalError = null) }
    fun onConfirmPwChanged(v: String) = _uiState.update { it.copy(confirmPassword = v, confirmPwError = null, generalError = null) }
    fun togglePasswordVisibility()    = _uiState.update { it.copy(isPasswordVisible  = !it.isPasswordVisible) }
    fun toggleConfirmPwVisibility()   = _uiState.update { it.copy(isConfirmPwVisible = !it.isConfirmPwVisible) }

    fun onSignup() {
        if (_uiState.value.isLoading) return
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, generalError = null) }
            val s = _uiState.value
            when (val result = registerUseCase(s.firstName, s.lastName, s.email, s.password, s.confirmPassword, s.station)) {
                is NetworkResult.Success -> {
                    _uiState.update { it.copy(isLoading = false) }
                    _events.emit(SignupEvent.NavigateToPendingApproval)
                }
                is NetworkResult.Error -> {
                    _uiState.update { it.copy(isLoading = false, generalError = result.message) }
                }
            }
        }
    }

    fun onNavigateToLogin() {
        viewModelScope.launch { _events.emit(SignupEvent.NavigateToLogin) }
    }
}
