package uz.mobilex.qiliq

// composeApp/src/iosMain/kotlin/NativeSheet.ios.kt

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.interop.LocalUIViewController
import androidx.compose.ui.window.ComposeUIViewController
import platform.UIKit.*

actual class NativeSheetController(
    private val parentViewController: UIViewController
) {
    private var sheetViewController: UIViewController? = null

    actual fun show(content: @Composable () -> Unit) {
        val composeVC = ComposeUIViewController {
            content()
        }

        composeVC.modalPresentationStyle = UIModalPresentationPageSheet

        composeVC.sheetPresentationController?.apply {
            setDetents(listOf(
                UISheetPresentationControllerDetent.mediumDetent(),
                UISheetPresentationControllerDetent.largeDetent()
            ))

            prefersGrabberVisible = true
            largestUndimmedDetentIdentifier = null
        }

        sheetViewController = composeVC

        parentViewController.presentViewController(
            viewControllerToPresent = composeVC,
            animated = true,
            completion = null
        )
    }

    actual fun dismiss() {
        sheetViewController?.dismissViewControllerAnimated(
            flag = true,
            completion = null
        )
        sheetViewController = null
    }
}

@Composable
actual fun rememberNativeSheetController(): NativeSheetController {
    val viewController = LocalUIViewController.current
    return remember { NativeSheetController(viewController) }
}