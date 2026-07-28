package com.warehub.wms.feature.auth.domain.model

/** Domain representation of the authenticated user. */
data class User(
    val id: Int,
    val name: String,
    val email: String,
    val role: String,
    val warehouseId: Int?,
    val permissions: Permissions,
)

/** RBAC permissions returned by the backend on login. */
data class Permissions(
    val orderStates: List<String>  = emptyList(),
    val uploads: List<String>      = emptyList(),
    val allWarehouses: Boolean     = false,
    val ewayBillAdmin: Boolean     = false,
    val ewayBillFilling: Boolean   = false,
    val supplySheet: Boolean       = false,
)
