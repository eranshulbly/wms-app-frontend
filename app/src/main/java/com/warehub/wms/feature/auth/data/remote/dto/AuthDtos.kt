package com.warehub.wms.feature.auth.data.remote.dto

import com.google.gson.annotations.SerializedName

// ── Request bodies ────────────────────────────────────────────────────────────

data class LoginRequest(
    val email: String,
    val password: String,
)

data class RegisterRequest(
    val email: String,
    val password: String,
    /** Full name (firstName + " " + lastName) sent as `username`. */
    val username: String,
)

// ── Successful response bodies ────────────────────────────────────────────────

data class LoginResponse(
    val success: Boolean = true,
    val token: String,
    val user: UserDto,
)

data class UserDto(
    @SerializedName("_id") val id: Int,
    @SerializedName("username") val name: String,
    val email: String,
    val role: String,
    @SerializedName("warehouse_id") val warehouseId: Int?,
    val permissions: PermissionsDto?,
)

data class PermissionsDto(
    @SerializedName("order_states")      val orderStates: List<String> = emptyList(),
    val uploads: List<String>            = emptyList(),
    @SerializedName("all_warehouses")    val allWarehouses: Boolean    = false,
    @SerializedName("eway_bill_admin")   val ewayBillAdmin: Boolean    = false,
    @SerializedName("eway_bill_filling") val ewayBillFilling: Boolean  = false,
    @SerializedName("supply_sheet")      val supplySheet: Boolean      = false,
)

data class RegisterResponse(
    val success: Boolean,
    val msg: String,
)

// ── Error envelope (all 4xx / 5xx from the backend) ──────────────────────────

data class ErrorResponse(
    val success: Boolean = false,
    val msg: String      = "An unexpected error occurred",
)
