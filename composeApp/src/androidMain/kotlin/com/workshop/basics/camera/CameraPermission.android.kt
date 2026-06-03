package com.workshop.basics.camera

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat

@Composable
actual fun rememberCameraPermissionState(): CameraPermissionState {
    val context = LocalContext.current

    // Check if permission is already granted at composition time
    var state by remember {
        mutableStateOf(
            if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED
            ) CameraPermissionState.Granted
            else CameraPermissionState.Unknown
        )
    }

    // rememberLauncherForActivityResult shows the system permission dialog.
    // The lambda receives true if the user tapped Allow, false if they tapped Deny.
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        state = if (granted) CameraPermissionState.Granted else CameraPermissionState.Denied
    }

    // Launch the request once when the composable first appears
    LaunchedEffect(Unit) {
        if (state is CameraPermissionState.Unknown) {
            launcher.launch(Manifest.permission.CAMERA)
        }
    }

    return state
}
