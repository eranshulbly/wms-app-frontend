package com.warehub.wms.feature.packing.data.remote.api

import com.warehub.wms.feature.packing.data.remote.dto.OrderDetailResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface PackingApi {
    @GET("orders/{orderId}/details")
    suspend fun getOrderDetails(@Path("orderId") orderId: String): Response<OrderDetailResponse>
}
