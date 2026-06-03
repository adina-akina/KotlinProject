package com.workshop.basics.camera

import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner

// 🧩 CHALLENGE 1 — Android Camera Preview
//
// AndroidView is the Compose escape hatch for legacy Android Views.
// Web mapping: like dropping a raw <video> element into a React component.
//
// 📖 CameraX preview guide: https://developer.android.com/training/camerax/preview
// 📖 CameraSelector: https://developer.android.com/reference/androidx/camera/core/CameraSelector

@Composable
actual fun CameraPreview(modifier: Modifier) {
    val lifecycleOwner = LocalLifecycleOwner.current

    AndroidView(
        factory = { ctx ->
            val previewView = PreviewView(ctx)
            val cameraProviderFuture = ProcessCameraProvider.getInstance(ctx)

            cameraProviderFuture.addListener({
                val cameraProvider = cameraProviderFuture.get()
                val preview = Preview.Builder().build()

                // 🧩 CHALLENGE 1a — Connect the preview to the view
                // PreviewView exposes a property that tells Preview where to render frames.
                // Hint: preview has a method to set a surface provider.

                // 🧩 CHALLENGE 1b — Choose the camera facing the user
                // CameraSelector has built-in constants for front and back cameras.

                // 🧩 CHALLENGE 1c — Bind preview + selector to the activity lifecycle
                // Always unbindAll() first to release any previously bound camera.
                // bindToLifecycle takes 3 arguments: lifecycleOwner, cameraSelector, preview.

            }, ContextCompat.getMainExecutor(ctx))

            previewView
        },
        modifier = modifier
    )
}

































// ╔══════════════════════════════════════════════════════════════════╗
// ║                                                                  ║
// ║               ⚠️  SPOILER WARNING — SOLUTIONS BELOW  ⚠️          ║
// ║                                                                  ║
// ║        Scroll past this only after attempting the challenge.     ║
// ║                                                                  ║
// ╚══════════════════════════════════════════════════════════════════╝

// SOLUTION — Challenge 1a:
//   preview.setSurfaceProvider(previewView.surfaceProvider)

// SOLUTION — Challenge 1b:
//   val cameraSelector = CameraSelector.DEFAULT_FRONT_CAMERA

// SOLUTION — Challenge 1c:
//   cameraProvider.unbindAll()
//   cameraProvider.bindToLifecycle(lifecycleOwner, cameraSelector, preview)
