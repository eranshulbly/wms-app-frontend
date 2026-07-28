package com.warehub.wms.feature.dashboard.presentation

data class DashboardUiState(
    val userName: String = "",
    val userRole: String = "",
    val isLoggingOut: Boolean = false,
    val error: String? = null,
)

sealed class DashboardEvent {
    data object NavigateToLogin : DashboardEvent()
    data object NavigateToPacking : DashboardEvent()
}
