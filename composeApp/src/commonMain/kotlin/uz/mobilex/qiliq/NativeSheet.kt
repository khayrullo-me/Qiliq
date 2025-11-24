package uz.mobilex.qiliq

// composeApp/src/commonMain/kotlin/NativeSheet.kt

import androidx.compose.runtime.Composable

expect class NativeSheetController {
    fun show(content: @Composable () -> Unit)
    fun dismiss()
}

@Composable
expect fun rememberNativeSheetController(): NativeSheetController