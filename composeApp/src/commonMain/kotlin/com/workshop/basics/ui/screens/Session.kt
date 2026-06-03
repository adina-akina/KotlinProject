package com.workshop.basics.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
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
    DisposableEffect(Unit) {
        setScreenOrientation(true)
        onDispose { setScreenOrientation(false) }
    }

    var timeLeft by remember { mutableStateOf(300) }
    LaunchedEffect(Unit) {
        while (timeLeft > 0) {
            delay(1000L)
            timeLeft--
        }
    }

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
                color = Color(0xFF5D59FF)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(onClick = onEndSession) {
                Text("End Session")
            }
        }
    }
}

// ─────────────────────────────────────────────────────────
// Challenge 3 — Draggable joint angle overlay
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

    // 🧩 CHALLENGE 3a — Compute the angle using Rust every time the knee moves
    // remember(key) { ... } recomputes the block whenever `key` changes.
    // Pass the three joint coordinates to RustBridge and receive the angle in degrees.
    // Hint: use hip, kneePosition and ankle — each has .x and .y properties.
    // 📖 https://developer.android.com/develop/ui/compose/state
    val angle = 0f // TODO: replace with remember(kneePosition) { RustBridge.computeJointAngle(...) }

    // 🧩 CHALLENGE 3b — Display the Rust-computed angle next to the knee point
    // Use a Text composable inside the Box, positioned with offset { IntOffset(x, y) }.
    // IntOffset uses pixels — the same coordinate space as the Canvas above it.
    // 📖 https://developer.android.com/develop/ui/compose/graphics/draw/overview
    Box(modifier = modifier) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    // Any drag on the canvas moves the knee point
                    detectDragGestures { _, dragAmount ->
                        kneePosition += dragAmount
                    }
                }
        ) {
            // Bones — lines connecting the joints
            drawLine(Color(0xFF5D59FF), start = hip, end = kneePosition, strokeWidth = 6f)
            drawLine(Color(0xFF5D59FF), start = kneePosition, end = ankle, strokeWidth = 6f)

            // Joint dots
            drawCircle(color = Color(0xFF5D59FF), radius = 18f, center = hip)
            drawCircle(color = Color.Green, radius = 22f, center = kneePosition) // draggable — green
            drawCircle(color = Color(0xFF5D59FF), radius = 18f, center = ankle)
        }

        // 🧩 CHALLENGE 3b — Display the Rust-computed angle next to the knee point
        // Use a Text composable inside the Box, positioned with offset { IntOffset(x, y) }.
        // IntOffset uses pixels — the same coordinate space as the Canvas above it.
        // Hint: position it at kneePosition.x + 32 and kneePosition.y - 16.
        // 📖 https://developer.android.com/develop/ui/compose/graphics/draw/overview
        // TODO: add a Text composable here
    }
}

































// ╔══════════════════════════════════════════════════════════════════╗
// ║                                                                  ║
// ║               ⚠️  SPOILER WARNING — SOLUTIONS BELOW  ⚠️          ║
// ║                                                                  ║
// ║        Scroll past this only after attempting the challenge.     ║
// ║                                                                  ║
// ╚══════════════════════════════════════════════════════════════════╝

// SOLUTION — Challenge 3a:
//   val angle = remember(kneePosition) {
//       RustBridge.computeJointAngle(
//           hip.x, hip.y,
//           kneePosition.x, kneePosition.y,
//           ankle.x, ankle.y
//       )
//   }

// SOLUTION — Challenge 3b:
//   Text(
//       text = "${angle.roundToInt()}°",
//       modifier = Modifier.offset {
//           IntOffset(
//               (kneePosition.x + 32f).roundToInt(),
//               (kneePosition.y - 16f).roundToInt()
//           )
//       },
//       style = TextStyle(
//           color = Color(0xFF5D59FF),
//           fontSize = 28.sp,
//           fontWeight = FontWeight.Bold
//       )
//   )
