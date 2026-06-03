package com.workshop.basics.camera

import androidx.compose.runtime.Composable

// Permission states — same sealed class pattern as Workshop 2's PatientScreenState.
// Web mapping: replaces `navigator.permissions.query({ name: 'camera' })`.
sealed class CameraPermissionState {
    data object Unknown : CameraPermissionState()
    data object Granted : CameraPermissionState()
    data object Denied : CameraPermissionState()
}

// Each platform implements its own permission request mechanism:
// Android uses ActivityResultContracts, iOS uses AVCaptureDevice.requestAccess.
@Composable
expect fun rememberCameraPermissionState(): CameraPermissionState
