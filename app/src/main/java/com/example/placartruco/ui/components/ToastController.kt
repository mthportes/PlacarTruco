package com.example.placartruco.ui.components

import androidx.compose.runtime.staticCompositionLocalOf
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class ToastEntry(
    val text: String,
    val id: Long = System.nanoTime(),
)

class ToastController {
    private val _current = MutableStateFlow<ToastEntry?>(null)
    val current: StateFlow<ToastEntry?> = _current.asStateFlow()

    fun show(text: String) {
        _current.value = ToastEntry(text)
    }

    fun dismiss() {
        _current.value = null
    }
}

val LocalToastController = staticCompositionLocalOf<ToastController> {
    error("ToastController not provided")
}
