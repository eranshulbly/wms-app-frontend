package com.warehub.wms.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.warehub.wms.feature.auth.presentation.login.LoginScreen
import com.warehub.wms.feature.auth.presentation.pending.PendingApprovalScreen
import com.warehub.wms.feature.auth.presentation.signup.SignupScreen
import com.warehub.wms.feature.dashboard.presentation.DashboardScreen
import com.warehub.wms.feature.packing.presentation.scan.ScanScreen

@Composable
fun NavGraph(
    navController: NavHostController = rememberNavController(),
) {
    NavHost(
        navController    = navController,
        startDestination = Screen.Login,
    ) {

        composable<Screen.Login> {
            LoginScreen(
                onNavigateToHome = {
                    navController.navigate(Screen.Home) {
                        popUpTo(Screen.Login) { inclusive = true }
                    }
                },
                onNavigateToSignup = {
                    navController.navigate(Screen.Signup)
                },
            )
        }

        composable<Screen.Signup> {
            SignupScreen(
                onNavigateToLogin = {
                    navController.popBackStack()
                },
                onNavigateToPendingApproval = {
                    navController.navigate(Screen.PendingApproval) {
                        popUpTo(Screen.Login) { inclusive = false }
                    }
                },
            )
        }

        composable<Screen.PendingApproval> {
            PendingApprovalScreen(
                onNavigateToLogin = {
                    navController.navigate(Screen.Login) {
                        popUpTo(0) { inclusive = true }
                    }
                },
            )
        }

        composable<Screen.PackingScan> {
            ScanScreen(
                onNavigateBack = { navController.popBackStack() },
            )
        }

        composable<Screen.Home> {
            DashboardScreen(
                onNavigateToLogin = {
                    navController.navigate(Screen.Login) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onNavigateToPacking = {
                    navController.navigate(Screen.PackingScan)
                },
            )
        }
    }
}
