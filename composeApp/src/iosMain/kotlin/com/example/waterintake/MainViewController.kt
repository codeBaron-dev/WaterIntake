package com.example.waterintake

import androidx.compose.ui.window.ComposeUIViewController
import com.example.waterintake.di.initKoinIos
import platform.UIKit.UIViewController

fun MainViewController(): UIViewController {
    // Initialize Koin before creating the UI
    initKoinIos()

    return ComposeUIViewController(
        configure = {
            // Enable proper handling of safe areas and keyboard
            enforceStrictPlistSanityCheck = false
        }
    ) {
        App()
    }
}