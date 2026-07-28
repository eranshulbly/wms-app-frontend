package com.warehub.wms.feature.auth.presentation.signup

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.warehub.wms.core.ui.components.WmsDropdownField
import com.warehub.wms.core.ui.components.WmsErrorBanner
import com.warehub.wms.core.ui.components.WmsPrimaryButton
import com.warehub.wms.core.ui.components.WmsTextField
import com.warehub.wms.core.ui.theme.WareHubBg
import com.warehub.wms.core.ui.theme.WareHubBlue
import com.warehub.wms.core.ui.theme.WareHubTextSecondary
import com.warehub.wms.feature.auth.presentation.login.WareHubLogo

private val WAREHOUSE_STATIONS = listOf(
    "PK-01 – Packing A",
    "PK-02 – Packing B",
    "PK-07 – Packing C",
    "ST-01 – Stacking",
    "DI-01 – Dispatch",
)

@Composable
fun SignupScreen(
    onNavigateToLogin: () -> Unit,
    onNavigateToPendingApproval: () -> Unit,
    viewModel: SignupViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            when (event) {
                SignupEvent.NavigateToLogin           -> onNavigateToLogin()
                SignupEvent.NavigateToPendingApproval -> onNavigateToPendingApproval()
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WareHubBg),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
        ) {
            Spacer(Modifier.height(48.dp))

            WareHubLogo()

            Spacer(Modifier.height(28.dp))

            Text(
                text = "Create account",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Set up your operator profile",
                style = MaterialTheme.typography.bodyMedium,
                color = WareHubTextSecondary,
            )

            Spacer(Modifier.height(24.dp))

            // First / Last name row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                WmsTextField(
                    value = uiState.firstName,
                    onValueChange = viewModel::onFirstNameChanged,
                    label = "First name",
                    placeholder = "Suresh",
                    imeAction = ImeAction.Next,
                    isError = uiState.firstNameError != null,
                    errorMessage = uiState.firstNameError,
                    modifier = Modifier.weight(1f),
                )
                WmsTextField(
                    value = uiState.lastName,
                    onValueChange = viewModel::onLastNameChanged,
                    label = "Last name",
                    placeholder = "Kumar",
                    imeAction = ImeAction.Next,
                    isError = uiState.lastNameError != null,
                    errorMessage = uiState.lastNameError,
                    modifier = Modifier.weight(1f),
                )
            }

            Spacer(Modifier.height(14.dp))

            WmsTextField(
                value = uiState.email,
                onValueChange = viewModel::onEmailChanged,
                label = "Work email",
                placeholder = "you@company.com",
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next,
                isError = uiState.emailError != null,
                errorMessage = uiState.emailError,
            )

            Spacer(Modifier.height(14.dp))

            WmsDropdownField(
                value = uiState.station,
                onValueChange = viewModel::onStationChanged,
                label = "Warehouse station",
                options = WAREHOUSE_STATIONS,
                placeholder = "Select station…",
            )

            Spacer(Modifier.height(14.dp))

            WmsTextField(
                value = uiState.password,
                onValueChange = viewModel::onPasswordChanged,
                label = "Password",
                placeholder = "Minimum 8 characters",
                isPassword = true,
                passwordVisible = uiState.isPasswordVisible,
                imeAction = ImeAction.Next,
                isError = uiState.passwordError != null,
                errorMessage = uiState.passwordError,
                trailingIcon = {
                    IconButton(onClick = viewModel::togglePasswordVisibility) {
                        Icon(
                            imageVector = if (uiState.isPasswordVisible)
                                Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                            contentDescription = null,
                            tint = WareHubTextSecondary,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                },
            )

            Spacer(Modifier.height(14.dp))

            WmsTextField(
                value = uiState.confirmPassword,
                onValueChange = viewModel::onConfirmPwChanged,
                label = "Confirm password",
                placeholder = "Repeat password",
                isPassword = true,
                passwordVisible = uiState.isConfirmPwVisible,
                imeAction = ImeAction.Done,
                onImeAction = viewModel::onSignup,
                isError = uiState.confirmPwError != null,
                errorMessage = uiState.confirmPwError,
                trailingIcon = {
                    IconButton(onClick = viewModel::toggleConfirmPwVisibility) {
                        Icon(
                            imageVector = if (uiState.isConfirmPwVisible)
                                Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                            contentDescription = null,
                            tint = WareHubTextSecondary,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                },
            )

            Spacer(Modifier.height(8.dp))

            if (!uiState.generalError.isNullOrBlank()) {
                WmsErrorBanner(message = uiState.generalError!!)
                Spacer(Modifier.height(12.dp))
            }

            Spacer(Modifier.height(8.dp))

            WmsPrimaryButton(
                text = "Create account",
                onClick = viewModel::onSignup,
                isLoading = uiState.isLoading,
            )

            Spacer(Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    "Already have an account? ",
                    style = MaterialTheme.typography.bodySmall,
                    color = WareHubTextSecondary,
                )
                TextButton(
                    onClick = viewModel::onNavigateToLogin,
                    contentPadding = PaddingValues(0.dp),
                ) {
                    Text(
                        "Sign in",
                        style = MaterialTheme.typography.bodySmall,
                        color = WareHubBlue,
                    )
                }
            }

            Spacer(Modifier.height(32.dp))
        }
    }
}
