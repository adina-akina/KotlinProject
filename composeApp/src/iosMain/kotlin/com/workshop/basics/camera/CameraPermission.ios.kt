package com.workshop.basics.camera

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import platform.AVFoundation.AVAuthorizationStatusAuthorized
import platform.AVFoundation.AVAuthorizationStatusDenied
import platform.AVFoundation.AVAuthorizationStatusRestricted
import platform.AVFoundation.AVCaptureDevice
import platform.AVFoundation.AVMediaTypeVideo

@Composable
actual fun rememberCameraPermissionState(): CameraPermissionState {
    var state by remember { mutableStateOf<CameraPermissionState>(CameraPermissionState.Unknown) }

    LaunchedEffect(Unit) {
        // Check existing status before showing the dialog
        when (AVCaptureDevice.authorizationStatusForMediaType(AVMediaTypeVideo)) {
            AVAuthorizationStatusAuthorized -> state = CameraPermissionState.Granted
            AVAuthorizationStatusDenied,
            AVAuthorizationStatusRestricted -> state = CameraPermissionState.Denied
            else -> {
                // Not yet determined — show the iOS system permission dialog
                // 📖 https://developer.apple.com/documentation/avfoundation/avcapturedevice/requestaccess(for:completionhandler:)
                AVCaptureDevice.requestAccessForMediaType(AVMediaTypeVideo) { granted ->
                    state = if (granted) CameraPermissionState.Granted else CameraPermissionState.Denied
                }
            }
        }
    }

    return state
}
