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

// iOS Camera Preview — Pre-implemented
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

            // Get the default video camera device and create an input from it.
            // AVCaptureDeviceInput wraps the device so the session can consume it.
            // deviceInputWithDevice:error: can fail, so we check before using the result.
            val device = AVCaptureDevice.defaultDeviceWithMediaType(AVMediaTypeVideo)
            val input = device?.let {
                memScoped {
                    val errorPtr = alloc<ObjCObjectVar<NSError?>>()
                    AVCaptureDeviceInput.deviceInputWithDevice(it, errorPtr.ptr)
                }
            }

            // Always call canAddInput() before adding — the docs explain why this check is mandatory.
            val inputAdded = input != null && session.canAddInput(input)
            if (inputAdded) {
                session.addInput(input!!)
            }

            // AVLayerVideoGravityResizeAspectFill is the equivalent of CSS object-fit: cover
            val previewLayer = AVCaptureVideoPreviewLayer(session = session)
            previewLayer.videoGravity = AVLayerVideoGravityResizeAspectFill

            val view = UIView()
            view.layer.addSublayer(previewLayer)

            // Guard with inputAdded: on the simulator there is no camera device,
            // so inputAdded is false and startRunning() is never called (avoids a crash).
            // On a physical device, Apple recommends calling this on a background thread.
            if (inputAdded) {
                session.startRunning()
            }

            view
        },
        update = { view ->
            // Keep the preview layer sized to the view — runs whenever bounds change (e.g. rotation).
            (view.layer.sublayers?.firstOrNull() as? AVCaptureVideoPreviewLayer)
                ?.frame = view.bounds
        },
        modifier = modifier
    )
}
