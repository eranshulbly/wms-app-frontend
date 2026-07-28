package com.warehub.wms.navigation

import kotlinx.serialization.Serializable

/**
 * Type-safe Navigation routes (Navigation Compose 2.8+).
 * Each object becomes a unique back-stack destination key.
 */
sealed class Screen {
    @Serializable data object Login           : Screen()
    @Serializable data object Signup          : Screen()
    @Serializable data object PendingApproval : Screen()
    @Serializable data object Home            : Screen()
    @Serializable data object PackingScan     : Screen()
}
