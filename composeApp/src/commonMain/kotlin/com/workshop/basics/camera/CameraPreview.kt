package com.workshop.basics.camera

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

// The `expect` declaration is the shared contract.
// Android and iOS each provide their own `actual` implementation below.
// Web mapping: this replaces `navigator.mediaDevices.getUserMedia()` —
// instead of the browser managing hardware, we bridge to the native camera APIs directly.
@Composable
expect fun CameraPreview(modifier: Modifier = Modifier)
