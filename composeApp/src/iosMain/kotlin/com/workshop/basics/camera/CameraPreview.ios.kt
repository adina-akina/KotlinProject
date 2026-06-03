package com.workshop.basics.camera

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.interop.UIKitView
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.ObjCObjectVar
import kotlinx.cinterop.alloc
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.ptr
import platform.AVFoundation.AVCaptureDevice
import platform.AVFoundation.AVCaptureDeviceInput
import platform.AVFoundation.AVCaptureSession
import platform.AVFoundation.AVCaptureVideoPreviewLayer
import platform.AVFoundation.AVLayerVideoGravityResizeAspectFill
import platform.AVFoundation.AVMediaTypeVideo
import platform.Foundation.NSError
import platform.UIKit.UIView

// 🧩 CHALLENGE 2 — iOS Camera Preview
//
// UIKitView is the iOS equivalent of AndroidView — it lets you drop a native
// UIKit view into a Compose layout.
// Web mapping: same <video> element concept, but the browser abstraction is gone.
// You wire AVCaptureSession → AVCaptureVideoPreviewLayer → UIView.layer manually.
//
// 📖 AVCaptureDevice: https://developer.apple.com/documentation/avfoundation/avcapturedevice
// 📖 AVCaptureVideoPreviewLayer: https://developer.apple.com/documentation/avfoundation/avcapturevideopreviewlayer

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun CameraPreview(modifier: Modifier) {
    UIKitView(
        factory = {
            val session = AVCaptureSession()

            // 🧩 CHALLENGE 2a — Get the front camera device and create an input
            // AVCaptureDevice.defaultDeviceWithMediaType returns the default camera.
            // AVCaptureDeviceInput wraps it so the session can consume it.
            // deviceInputWithDevice:error: can fail, so we check before using the result.
            val device = AVCaptureDevice.defaultDeviceWithMediaType(AVMediaTypeVideo)
            val input = device?.let {
                memScoped {
                    val errorPtr = alloc<ObjCObjectVar<NSError?>>()
                    AVCaptureDeviceInput.deviceInputWithDevice(it, errorPtr.ptr)
                }
            }

            // 🧩 CHALLENGE 2b — Add the input to the session safely
            // Always call canAddInput() first — the docs explain why this matters.
            if (input != null && session.canAddInput(input)) {
                session.addInput(input)
            }

            // 🧩 CHALLENGE 2c — Configure the preview layer fill mode
            // AVLayerVideoGravityResizeAspectFill is the equivalent of CSS object-fit: cover
            val previewLayer = AVCaptureVideoPreviewLayer(session = session)
            previewLayer.videoGravity = AVLayerVideoGravityResizeAspectFill

            val view = UIView()
            view.layer.addSublayer(previewLayer)

            // 🧩 CHALLENGE 2d — Start the camera stream
            // One method call. Note: in production this should run on a background thread.
            session.startRunning()

            view
        },
        update = { view ->
            // 🧩 CHALLENGE 2e — Keep the preview layer sized to the view
            // The update lambda runs whenever the view's bounds change (e.g. rotation).
            (view.layer.sublayers?.firstOrNull() as? AVCaptureVideoPreviewLayer)
                ?.frame = view.bounds
        },
        modifier = modifier
    )
}
