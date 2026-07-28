package com.warehub.wms.feature.packing.domain.repository

import com.warehub.wms.core.network.NetworkResult
import com.warehub.wms.feature.packing.domain.model.PicklistOrder

interface PackingRepository {
    suspend fun getOrderDetails(orderId: String): NetworkResult<PicklistOrder>
}
