package uz.mobilex.qiliq

import androidx.compose.runtime.Composable

actual class NativeSheetController {
    actual fun show(content: @Composable (() -> Unit)) {
    }

    actual fun dismiss() {
    }
}

@Composable
actual fun rememberNativeSheetController(): NativeSheetController {
    TODO("Not yet implemented")
}