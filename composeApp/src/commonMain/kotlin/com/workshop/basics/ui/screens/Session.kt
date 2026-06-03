package com.workshop.basics.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.workshop.basics.RustBridge
import com.workshop.basics.camera.CameraPermissionState
import com.workshop.basics.camera.CameraPreview
import com.workshop.basics.camera.rememberCameraPermissionState
import com.workshop.basics.setScreenOrientation
import com.workshop.basics.ui.utils.formatSessionTime
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

@Composable
fun SessionScreen(onEndSession: () -> Unit) {
    // Lock to landscape when entering, restore on exit (same as Workshop 2)
    DisposableEffect(Unit) {
        setScreenOrientation(true)
        onDispose { setScreenOrientation(false) }
    }

    // Countdown timer — same as Workshop 2
    var timeLeft by remember { mutableStateOf(300) }
    LaunchedEffect(Unit) {
        while (timeLeft > 0) {
            delay(1000L)
            timeLeft--
        }
    }

    // Camera permission state — pre-wired, not a challenge
    val permissionState = rememberCameraPermissionState()

    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {

        when (permissionState) {
            is CameraPermissionState.Granted -> {
                // Camera feed fills the landscape screen
                CameraPreview(modifier = Modifier.fillMaxSize())
                // Angle overlay sits on top — drag anywhere to move the knee point
                AngleOverlay(modifier = Modifier.fillMaxSize())
            }
            is CameraPermissionState.Denied -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        text = "Camera access denied.\nPlease enable it in Settings.",
                        color = Color.White,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
            is CameraPermissionState.Unknown -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = Color.White)
                }
            }
        }

        // Timer + End Session overlaid in the top-right corner
        Column(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp),
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = formatSessionTime(timeLeft),
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = onEndSession) {
                Text("End Session")
            }
        }
    }
}

// ─────────────────────────────────────────────────────────
// Challenge 4 — Draggable joint angle overlay
// Three dots represent a simplified leg: Hip (fixed) → Knee (draggable) → Ankle (fixed)
// Drag anywhere on the screen to move the Knee and watch the angle update in real time.
// The angle is computed by the Rust library via RustBridge.
// ─────────────────────────────────────────────────────────

@Composable
fun AngleOverlay(modifier: Modifier = Modifier) {
    // Fixed joint positions (in pixels, relative to the canvas)
    val hip = Offset(300f, 200f)
    val ankle = Offset(300f, 700f)

    // The knee is draggable — drag anywhere on the canvas to move it
    var kneePosition by remember { mutableStateOf(Offset(500f, 450f)) }

    // 🧩 CHALLENGE 4a — Compute the angle using Rust every time the knee moves
    // remember(key) { ... } recomputes the block whenever `key` changes.
    // Pass the three joint coordinates to RustBridge and receive the angle in degrees.
    // 📖 https://developer.android.com/develop/ui/compose/state
    val angle = remember(kneePosition) {
        RustBridge.computeJointAngle(
            hip.x, hip.y,
            kneePosition.x, kneePosition.y,
            ankle.x, ankle.y
        )
    }

    val textMeasurer = rememberTextMeasurer()

    Canvas(
        modifier = modifier.pointerInput(Unit) {
            // Any drag on the canvas moves the knee point
            detectDragGestures { _, dragAmount ->
                kneePosition += dragAmount
            }
        }
    ) {
        // Bones — lines connecting the joints
        drawLine(Color.White.copy(alpha = 0.8f), start = hip, end = kneePosition, strokeWidth = 6f)
        drawLine(Color.White.copy(alpha = 0.8f), start = kneePosition, end = ankle, strokeWidth = 6f)

        // Joint dots
        drawCircle(color = Color(0xFF5D59FF), radius = 18f, center = hip)
        drawCircle(color = Color.Yellow, radius = 22f, center = kneePosition) // draggable — yellow
        drawCircle(color = Color(0xFF5D59FF), radius = 18f, center = ankle)

        // 🧩 CHALLENGE 4b — Display the Rust-computed angle next to the knee point
        // Use drawText with a TextMeasurer to render text on the canvas.
        // 📖 https://developer.android.com/develop/ui/compose/graphics/draw/overview
        drawText(
            textMeasurer = textMeasurer,
            text = "${angle.roundToInt()}°",
            topLeft = Offset(kneePosition.x + 32f, kneePosition.y - 16f),
            style = TextStyle(
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        )
    }
}
