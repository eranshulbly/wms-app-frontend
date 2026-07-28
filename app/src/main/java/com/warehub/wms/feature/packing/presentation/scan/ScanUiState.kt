package com.warehub.wms.feature.packing.presentation.scan

import com.warehub.wms.feature.packing.domain.model.PicklistOrder

data class ScanUiState(
    val inputBarcode: String = "",
    val isLoading: Boolean = false,
    val order: PicklistOrder? = null,
    val error: String? = null,
)
