package com.warehub.wms.feature.auth.presentation.login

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Inventory2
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.warehub.wms.core.ui.components.WmsErrorBanner
import com.warehub.wms.core.ui.components.WmsPrimaryButton
import com.warehub.wms.core.ui.components.WmsTextField
import com.warehub.wms.core.ui.theme.WareHubBg
import com.warehub.wms.core.ui.theme.WareHubBlue
import com.warehub.wms.core.ui.theme.WareHubNavy
import com.warehub.wms.core.ui.theme.WareHubTextSecondary
import com.warehub.wms.core.ui.theme.WareHubTextTertiary
import com.warehub.wms.core.ui.theme.White

@Composable
fun LoginScreen(
    onNavigateToHome: () -> Unit,
    onNavigateToSignup: () -> Unit,
    viewModel: LoginViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            when (event) {
                LoginEvent.NavigateToHome   -> onNavigateToHome()
                LoginEvent.NavigateToSignup -> onNavigateToSignup()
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
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            // ── Main content ──────────────────────────────────────────────────
            Column(
                modifier = Modifier.padding(horizontal = 24.dp),
            ) {
                Spacer(Modifier.height(56.dp))

                WareHubLogo()

                Spacer(Modifier.height(36.dp))

                Text(
                    text = "Welcome back",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Sign in to your account",
                    style = MaterialTheme.typography.bodyMedium,
                    color = WareHubTextSecondary,
                )

                Spacer(Modifier.height(28.dp))

                // Email
                WmsTextField(
                    value = uiState.email,
                    onValueChange = viewModel::onEmailChanged,
                    label = "Email address",
                    placeholder = "you@company.com",
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next,
                    isError = uiState.emailError != null,
                    errorMessage = uiState.emailError,
                )

                Spacer(Modifier.height(14.dp))

                // Password
                WmsTextField(
                    value = uiState.password,
                    onValueChange = viewModel::onPasswordChanged,
                    label = "Password",
                    placeholder = "••••••••",
                    isPassword = true,
                    passwordVisible = uiState.isPasswordVisible,
                    imeAction = ImeAction.Done,
                    onImeAction = viewModel::onLogin,
                    isError = uiState.passwordError != null,
                    errorMessage = uiState.passwordError,
                    trailingIcon = {
                        IconButton(onClick = viewModel::togglePasswordVisibility) {
                            Icon(
                                imageVector = if (uiState.isPasswordVisible)
                                    Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                                contentDescription = if (uiState.isPasswordVisible)
                                    "Hide password" else "Show password",
                                tint = WareHubTextSecondary,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    },
                )

                // Forgot password
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.CenterEnd,
                ) {
                    TextButton(
                        onClick = { /* TODO: forgot password */ },
                        contentPadding = PaddingValues(vertical = 8.dp),
                    ) {
                        Text(
                            text = "Forgot password?",
                            style = MaterialTheme.typography.bodySmall,
                            color = WareHubBlue,
                        )
                    }
                }

                // General error banner
                if (!uiState.generalError.isNullOrBlank()) {
                    WmsErrorBanner(message = uiState.generalError!!)
                    Spacer(Modifier.height(12.dp))
                }

                Spacer(Modifier.height(4.dp))

                WmsPrimaryButton(
                    text = "Sign in",
                    onClick = viewModel::onLogin,
                    isLoading = uiState.isLoading,
                )

                Spacer(Modifier.height(20.dp))

                // Create account link
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        "Don't have an account? ",
                        style = MaterialTheme.typography.bodySmall,
                        color = WareHubTextSecondary,
                    )
                    TextButton(
                        onClick = viewModel::onNavigateToSignup,
                        contentPadding = PaddingValues(0.dp),
                    ) {
                        Text(
                            "Create one",
                            style = MaterialTheme.typography.bodySmall,
                            color = WareHubBlue,
                        )
                    }
                }
            }

            // ── Footer ────────────────────────────────────────────────────────
            Text(
                text = "WareHub v2.4 · Enterprise edition",
                style = MaterialTheme.typography.labelSmall,
                color = WareHubTextTertiary,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
            )
        }
    }
}

// ── Shared logo composable (reused on signup screen too) ─────────────────────

@Composable
fun WareHubLogo() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(9.dp))
                .background(WareHubNavy),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Outlined.Inventory2,
                contentDescription = null,
                tint = White,
                modifier = Modifier.size(20.dp),
            )
        }
        Spacer(Modifier.width(10.dp))
        Column {
            Text(
                text = "WareHub",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Text(
                text = "Warehouse operations platform",
                style = MaterialTheme.typography.labelSmall,
                color = WareHubTextSecondary,
            )
        }
    }
}
