package com.warehub.wms.core.scanner

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalContext

/**
 * DataWedge integration for Zebra devices.
 *
 * Configure your DataWedge profile:
 *   - Associated app: com.warehub.wms
 *   - Intent output plugin → enabled
 *   - Intent action: com.warehub.wms.SCAN
 *   - Intent delivery: Broadcast intent
 *
 * This composable registers/unregisters the receiver with the Compose lifecycle.
 */
const val DATAWEDGE_ACTION = "com.warehub.wms.SCAN"
const val DATAWEDGE_EXTRA_DATA = "com.symbol.datawedge.data_string"

@Composable
fun DataWedgeScanner(onScan: (barcode: String) -> Unit) {
    val context = LocalContext.current

    DisposableEffect(Unit) {
        val receiver = object : BroadcastReceiver() {
            override fun onReceive(ctx: Context, intent: Intent) {
                val barcode = intent.getStringExtra(DATAWEDGE_EXTRA_DATA)
                if (!barcode.isNullOrBlank()) onScan(barcode.trim())
            }
        }
        val filter = IntentFilter(DATAWEDGE_ACTION)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            context.registerReceiver(receiver, filter, Context.RECEIVER_EXPORTED)
        } else {
            context.registerReceiver(receiver, filter)
        }

        onDispose { context.unregisterReceiver(receiver) }
    }
}
