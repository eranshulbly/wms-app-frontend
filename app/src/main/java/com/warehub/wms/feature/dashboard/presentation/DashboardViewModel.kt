package com.warehub.wms.feature.dashboard.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.warehub.wms.core.storage.TokenDataStore
import com.warehub.wms.feature.auth.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val tokenDataStore: TokenDataStore,
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<DashboardEvent>()
    val events: SharedFlow<DashboardEvent> = _events.asSharedFlow()

    init {
        loadUserInfo()
    }

    private fun loadUserInfo() {
        viewModelScope.launch {
            val name = tokenDataStore.getUserName().first() ?: ""
            val role = tokenDataStore.getUserRole().first() ?: ""
            _uiState.update { it.copy(userName = name, userRole = role) }
        }
    }

    fun onPackingClick() {
        viewModelScope.launch {
            _events.emit(DashboardEvent.NavigateToPacking)
        }
    }

    fun onLogout() {
        if (_uiState.value.isLoggingOut) return
        viewModelScope.launch {
            _uiState.update { it.copy(isLoggingOut = true, error = null) }
            authRepository.logout()
            _uiState.update { it.copy(isLoggingOut = false) }
            _events.emit(DashboardEvent.NavigateToLogin)
        }
    }
}
