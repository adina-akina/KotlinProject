package com.workshop.basics.camera

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

// On a physical iOS device the real implementation would use:
//   AVCaptureDevice.requestAccessForMediaType(AVMediaTypeVideo) { granted: Boolean ->
//       state = if (granted) CameraPermissionState.Granted else CameraPermissionState.Denied
//   }
// and check AVCaptureDevice.authorizationStatusForMediaType(AVMediaTypeVideo) first.
//
// The iOS simulator has no camera hardware, so permission handling does not apply there.
// We return Granted so the rest of the Session screen (overlay, Rust angle, timer) renders
// and can be tested in the simulator.

@Composable
actual fun rememberCameraPermissionState(): CameraPermissionState {
    var state by remember { mutableStateOf<CameraPermissionState>(CameraPermissionState.Unknown) }
    LaunchedEffect(Unit) {
        // On a physical device use AVCaptureDevice.requestAccessForMediaType to show the
        // system permission dialog and map the result to Granted/Denied.
        // 📖 https://developer.apple.com/documentation/avfoundation/avcapturedevice/requestaccess(for:completionhandler:)
        // The simulator has no camera hardware so we return Granted directly.
        state = CameraPermissionState.Granted
    }
    return state
}
