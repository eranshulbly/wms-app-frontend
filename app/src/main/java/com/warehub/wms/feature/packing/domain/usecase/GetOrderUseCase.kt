package com.warehub.wms.feature.packing.domain.usecase

import com.warehub.wms.core.network.NetworkResult
import com.warehub.wms.feature.packing.domain.model.PicklistOrder
import com.warehub.wms.feature.packing.domain.repository.PackingRepository
import javax.inject.Inject

class GetOrderUseCase @Inject constructor(
    private val repository: PackingRepository,
) {
    suspend operator fun invoke(rawBarcode: String): NetworkResult<PicklistOrder> {
        val orderId = rawBarcode.trim()
        if (orderId.isBlank()) return NetworkResult.Error(message = "Please enter a valid order ID")
        return repository.getOrderDetails(orderId)
    }
}
