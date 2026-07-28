package com.warehub.wms.feature.packing.data.repository

import com.google.gson.Gson
import com.warehub.wms.core.network.NetworkResult
import com.warehub.wms.feature.auth.data.remote.dto.ErrorResponse
import com.warehub.wms.feature.packing.data.remote.api.PackingApi
import com.warehub.wms.feature.packing.domain.model.PicklistOrder
import com.warehub.wms.feature.packing.domain.model.PicklistProduct
import com.warehub.wms.feature.packing.domain.repository.PackingRepository
import retrofit2.Response
import java.io.IOException
import javax.inject.Inject

class PackingRepositoryImpl @Inject constructor(
    private val api: PackingApi,
    private val gson: Gson,
) : PackingRepository {

    override suspend fun getOrderDetails(orderId: String): NetworkResult<PicklistOrder> =
        safeCall {
            val response = api.getOrderDetails(orderId)
            if (response.isSuccessful) {
                val dto = response.body()?.order
                    ?: return@safeCall NetworkResult.Error(404, "Order not found")
                NetworkResult.Success(
                    PicklistOrder(
                        orderId         = dto.orderId,
                        originalOrderId = dto.originalOrderId,
                        dealerName      = dto.dealerName,
                        orderDate       = dto.orderDate,
                        status          = dto.status,
                        assignedTo      = dto.assignedTo,
                        products        = dto.products.map { p ->
                            PicklistProduct(
                                productId       = p.productId,
                                sku             = p.productString,
                                name            = p.name,
                                quantityOrdered = p.quantityOrdered,
                                quantityPacked  = p.quantityPacked,
                            )
                        },
                    )
                )
            } else {
                NetworkResult.Error(response.code(), parseError(response))
            }
        }

    private suspend fun <T> safeCall(block: suspend () -> NetworkResult<T>): NetworkResult<T> =
        try {
            block()
        } catch (e: IOException) {
            NetworkResult.Error(message = "No internet connection. Please check your network.")
        } catch (e: Exception) {
            NetworkResult.Error(message = e.message ?: "An unexpected error occurred.")
        }

    private fun parseError(response: Response<*>): String =
        try {
            gson.fromJson(response.errorBody()?.string(), ErrorResponse::class.java).msg
        } catch (e: Exception) {
            "Error ${response.code()}: Something went wrong."
        }
}
