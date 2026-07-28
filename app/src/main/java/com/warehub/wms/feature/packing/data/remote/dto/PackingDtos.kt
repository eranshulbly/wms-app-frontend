package com.warehub.wms.feature.packing.data.remote.dto

import com.google.gson.annotations.SerializedName

data class OrderDetailResponse(
    val success: Boolean,
    val order: OrderDetailDto?,
)

data class OrderDetailDto(
    @SerializedName("order_request_id")  val orderId: String,
    @SerializedName("original_order_id") val originalOrderId: String?,
    @SerializedName("dealer_name")       val dealerName: String,
    @SerializedName("order_date")        val orderDate: String,
    val status: String,
    @SerializedName("assigned_to")       val assignedTo: String?,
    val products: List<OrderProductDto> = emptyList(),
)

data class OrderProductDto(
    @SerializedName("product_id")          val productId: Int,
    @SerializedName("product_string")      val productString: String?,
    val name: String,
    @SerializedName("quantity_ordered")    val quantityOrdered: Int,
    @SerializedName("quantity_packed")     val quantityPacked: Int,
)
