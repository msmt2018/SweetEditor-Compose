package com.qiplat.compose.sweeteditor.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

/**
 * Android launcher entry point for the Compose Multiplatform example.
 *
 * The launcher activity is Android-specific; the actual demo UI remains in
 * commonMain so that the other Compose targets can reuse it.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            App()
        }
    }
}
