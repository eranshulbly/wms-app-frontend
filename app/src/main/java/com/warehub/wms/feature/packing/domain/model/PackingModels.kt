package com.warehub.wms.feature.packing.domain.model

data class PicklistOrder(
    val orderId: String,
    val originalOrderId: String?,
    val dealerName: String,
    val orderDate: String,
    val status: String,
    val assignedTo: String?,
    val products: List<PicklistProduct>,
)

data class PicklistProduct(
    val productId: Int,
    val sku: String?,
    val name: String,
    val quantityOrdered: Int,
    val quantityPacked: Int,
)
