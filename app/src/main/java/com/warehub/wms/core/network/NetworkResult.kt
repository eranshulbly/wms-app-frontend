package com.warehub.wms.core.network

/**
 * Wraps every API call result. Business logic and ViewModels only ever
 * see Success or Error — no raw exceptions escape the repository layer.
 */
sealed class NetworkResult<out T> {
    data class Success<T>(val data: T) : NetworkResult<T>()
    data class Error(val code: Int = -1, val message: String) : NetworkResult<Nothing>()
}

inline fun <T> NetworkResult<T>.onSuccess(action: (T) -> Unit): NetworkResult<T> {
    if (this is NetworkResult.Success) action(data)
    return this
}

inline fun <T> NetworkResult<T>.onError(
    action: (code: Int, message: String) -> Unit
): NetworkResult<T> {
    if (this is NetworkResult.Error) action(code, message)
    return this
}

fun <T> NetworkResult<T>.getOrNull(): T? =
    if (this is NetworkResult.Success) data else null
