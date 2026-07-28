package com.warehub.wms.feature.packing.presentation.scan

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.QrCodeScanner
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.warehub.wms.core.scanner.CameraScanner
import com.warehub.wms.core.scanner.DataWedgeScanner
import com.warehub.wms.core.ui.theme.WareHubBg
import com.warehub.wms.core.ui.theme.WareHubBlueSurf
import com.warehub.wms.core.ui.theme.WareHubGreen
import com.warehub.wms.core.ui.theme.WareHubNavy
import com.warehub.wms.core.ui.theme.WareHubRed
import com.warehub.wms.core.ui.theme.WareHubRedSurf
import com.warehub.wms.core.ui.theme.WareHubTextPrimary
import com.warehub.wms.core.ui.theme.WareHubTextSecondary
import com.warehub.wms.core.ui.theme.White
import com.warehub.wms.feature.packing.domain.model.PicklistOrder
import com.warehub.wms.feature.packing.domain.model.PicklistProduct

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScanScreen(
    onNavigateBack: () -> Unit,
    viewModel: ScanViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var showCamera by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val keyboard = LocalSoftwareKeyboardController.current

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted -> if (granted) showCamera = true }

    // DataWedge: receives barcode from Zebra hardware scanner
    DataWedgeScanner { barcode ->
        showCamera = false
        viewModel.onScanSubmit(barcode)
    }

    if (showCamera) {
        CameraScanner(
            onBarcodeDetected = { barcode ->
                showCamera = false
                viewModel.onScanSubmit(barcode)
            },
            onClose = { showCamera = false },
        )
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Packing", color = White, fontWeight = FontWeight.Bold)
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            Icons.AutoMirrored.Outlined.ArrowBack,
                            contentDescription = "Back",
                            tint = White,
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = WareHubNavy),
            )
        },
        containerColor = WareHubBg,
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 20.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            when {
                uiState.isLoading -> LoadingState()

                uiState.order != null -> OrderFoundState(
                    order = uiState.order!!,
                    onScanAnother = viewModel::onReset,
                )

                else -> IdleState(
                    barcode = uiState.inputBarcode,
                    error = uiState.error,
                    onBarcodeChange = viewModel::onBarcodeInput,
                    onSubmit = {
                        keyboard?.hide()
                        viewModel.onScanSubmit()
                    },
                    onCameraClick = {
                        if (ContextCompat.checkSelfPermission(
                                context, Manifest.permission.CAMERA
                            ) == PackageManager.PERMISSION_GRANTED
                        ) {
                            showCamera = true
                        } else {
                            cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                        }
                    },
                )
            }
        }
    }
}

// ── States ────────────────────────────────────────────────────────────────────

@Composable
private fun IdleState(
    barcode: String,
    error: String?,
    onBarcodeChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onCameraClick: () -> Unit,
) {
    Spacer(Modifier.height(32.dp))

    // Scanner icon
    Box(
        modifier = Modifier
            .size(120.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(WareHubBlueSurf),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = Icons.Outlined.QrCodeScanner,
            contentDescription = null,
            tint = WareHubNavy,
            modifier = Modifier.size(64.dp),
        )
    }

    Spacer(Modifier.height(20.dp))

    Text(
        text = "Scan Picklist",
        style = MaterialTheme.typography.headlineSmall,
        fontWeight = FontWeight.Bold,
        color = WareHubTextPrimary,
    )
    Spacer(Modifier.height(6.dp))
    Text(
        text = "Press the scan button on your device\nor enter the order ID manually",
        style = MaterialTheme.typography.bodyMedium,
        color = WareHubTextSecondary,
        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
    )

    Spacer(Modifier.height(36.dp))

    // Manual entry
    OutlinedTextField(
        value = barcode,
        onValueChange = onBarcodeChange,
        label = { Text("Order ID / Barcode") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
        keyboardOptions = KeyboardOptions(
            capitalization = KeyboardCapitalization.Characters,
            imeAction = ImeAction.Search,
        ),
        keyboardActions = KeyboardActions(onSearch = { onSubmit() }),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = WareHubNavy,
            focusedLabelColor = WareHubNavy,
        ),
        isError = error != null,
        supportingText = error?.let { { Text(it, color = WareHubRed) } },
    )

    Spacer(Modifier.height(12.dp))

    Button(
        onClick = onSubmit,
        enabled = barcode.isNotBlank(),
        modifier = Modifier.fillMaxWidth().height(50.dp),
        colors = ButtonDefaults.buttonColors(containerColor = WareHubNavy),
        shape = RoundedCornerShape(10.dp),
    ) {
        Text("Search Order", fontWeight = FontWeight.SemiBold)
    }

    Spacer(Modifier.height(16.dp))

    HorizontalDivider(color = Color(0xFFE0E0E0))

    Spacer(Modifier.height(16.dp))

    FilledTonalButton(
        onClick = onCameraClick,
        modifier = Modifier.fillMaxWidth().height(50.dp),
        shape = RoundedCornerShape(10.dp),
    ) {
        Icon(Icons.Outlined.CameraAlt, contentDescription = null, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(8.dp))
        Text("Scan with Camera")
    }
}

@Composable
private fun LoadingState() {
    Spacer(Modifier.height(80.dp))
    CircularProgressIndicator(color = WareHubNavy, strokeWidth = 3.dp)
    Spacer(Modifier.height(20.dp))
    Text(
        text = "Looking up order…",
        style = MaterialTheme.typography.bodyLarge,
        color = WareHubTextSecondary,
    )
}

@Composable
private fun OrderFoundState(order: PicklistOrder, onScanAnother: () -> Unit) {
    // Status badge colours
    val (badgeBg, badgeFg) = when (order.status.lowercase()) {
        "open"    -> WareHubBlueSurf to WareHubNavy
        "picking" -> Color(0xFFFFF8E1) to Color(0xFFE65100)
        "packed"  -> Color(0xFFE8F5E9) to Color(0xFF2E7D32)
        else      -> Color(0xFFF5F5F5) to WareHubTextSecondary
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Icon(Icons.Outlined.CheckCircle, contentDescription = null, tint = WareHubGreen, modifier = Modifier.size(22.dp))
        Spacer(Modifier.width(8.dp))
        Text("Order found", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, color = WareHubGreen)
    }

    Spacer(Modifier.height(16.dp))

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column {
                    Text(order.orderId, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = WareHubTextPrimary)
                    if (!order.originalOrderId.isNullOrBlank()) {
                        Text(order.originalOrderId, style = MaterialTheme.typography.bodySmall, color = WareHubTextSecondary)
                    }
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(badgeBg)
                        .padding(horizontal = 10.dp, vertical = 4.dp),
                ) {
                    Text(
                        order.status.replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Medium,
                        color = badgeFg,
                    )
                }
            }

            Spacer(Modifier.height(12.dp))
            HorizontalDivider(color = Color(0xFFF0F0F0))
            Spacer(Modifier.height(12.dp))

            InfoRow("Customer", order.dealerName)
            if (!order.assignedTo.isNullOrBlank()) {
                Spacer(Modifier.height(6.dp))
                InfoRow("Assigned to", order.assignedTo)
            }

            Spacer(Modifier.height(16.dp))
            Text(
                "${order.products.size} items",
                style = MaterialTheme.typography.labelMedium,
                color = WareHubTextSecondary,
                fontWeight = FontWeight.SemiBold,
            )
            Spacer(Modifier.height(8.dp))

            order.products.forEachIndexed { index, product ->
                ProductRow(product)
                if (index < order.products.lastIndex) {
                    HorizontalDivider(color = Color(0xFFF5F5F5), modifier = Modifier.padding(vertical = 6.dp))
                }
            }
        }
    }

    Spacer(Modifier.height(20.dp))

    FilledTonalButton(
        onClick = onScanAnother,
        modifier = Modifier.fillMaxWidth().height(50.dp),
        shape = RoundedCornerShape(10.dp),
    ) {
        Icon(Icons.Outlined.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(8.dp))
        Text("Scan Another")
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row {
        Text("$label: ", style = MaterialTheme.typography.bodySmall, color = WareHubTextSecondary)
        Text(value, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium, color = WareHubTextPrimary)
    }
}

@Composable
private fun ProductRow(product: PicklistProduct) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                product.name,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = WareHubTextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            if (!product.sku.isNullOrBlank()) {
                Text(product.sku, style = MaterialTheme.typography.bodySmall, color = WareHubTextSecondary)
            }
        }
        Spacer(Modifier.width(12.dp))
        Text(
            "× ${product.quantityOrdered}",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = WareHubNavy,
        )
    }
}
