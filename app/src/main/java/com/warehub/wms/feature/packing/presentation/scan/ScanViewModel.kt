package com.warehub.wms.feature.packing.presentation.scan

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.warehub.wms.core.network.NetworkResult
import com.warehub.wms.feature.packing.domain.usecase.GetOrderUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ScanViewModel @Inject constructor(
    private val getOrder: GetOrderUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ScanUiState())
    val uiState: StateFlow<ScanUiState> = _uiState.asStateFlow()

    fun onBarcodeInput(value: String) {
        _uiState.update { it.copy(inputBarcode = value, error = null) }
    }

    fun onScanSubmit(barcode: String = _uiState.value.inputBarcode) {
        if (_uiState.value.isLoading) return
        val trimmed = barcode.trim()
        if (trimmed.isBlank()) return
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null, order = null, inputBarcode = trimmed) }
            when (val result = getOrder(trimmed)) {
                is NetworkResult.Success -> _uiState.update {
                    it.copy(isLoading = false, order = result.data)
                }
                is NetworkResult.Error   -> _uiState.update {
                    it.copy(isLoading = false, error = result.message ?: "Order not found")
                }
            }
        }
    }

    fun onReset() {
        _uiState.update { ScanUiState() }
    }
}
