package com.jvanev.android.carmate.ui.screen.util

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.jvanev.android.carmate.BuildConfig
import com.jvanev.android.carmate.data.model.DebugMessage
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

abstract class BaseViewModel : ViewModel() {
    var loading by mutableStateOf(false)
        private set

    var hasResponseError by mutableStateOf(false)
        private set

    var connectionUnavailable by mutableStateOf(false)
        private set

    var debugMessage by mutableStateOf<DebugMessage?>(null)
        private set

    fun clearResponseError() {
        hasResponseError = false
    }

    fun clearConnectionError() {
        connectionUnavailable = false
    }

    fun clearDebugMessage() {
        debugMessage = null
    }

    fun CoroutineScope.launchRequest(request: suspend () -> Unit): Job {
        clearConnectionError()

        return launch {
            loading = true

            try {
                request()
            } catch (e: HttpException) {
                hasResponseError = true

                Log.d(TAG, "Server respond with a HTTP error", e)

                if (BuildConfig.DEBUG_ENABLED) {
                    debugMessage = DebugMessage(
                        title = TAG,
                        body = e.message ?: "Server respond with HTTP ${e.code()}",
                    )
                }
            } catch (e: IOException) {
                connectionUnavailable = true

                Log.d(TAG, "An I/O error occurred while executing network request", e)

                if (BuildConfig.DEBUG_ENABLED) {
                    debugMessage = DebugMessage(
                        title = TAG,
                        body = e.message ?: "An I/O error occurred while executing network request",
                    )
                }
            } catch (e: Exception) {
                Log.e(TAG, "An unexpected error occurred while executing network request", e)

                if (BuildConfig.DEBUG_ENABLED) {
                    debugMessage = DebugMessage(
                        title = TAG,
                        body = e.message
                            ?: "An unexpected error occurred while executing network request",
                    )
                }
            } finally {
                loading = false
            }
        }
    }
}

private const val TAG = "BaseViewModel"
