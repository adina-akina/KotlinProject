package com.workshop.basics

// iOS implementation note:
// In a fully wired setup, this would call the Rust library via Kotlin/Native cinterop:
//   import akina_core.compute_joint_angle
//   actual fun computeJointAngle(...) = compute_joint_angle(ax, ay, bx, by, cx, cy)
//
// The .def file at composeApp/src/iosMain/interop/akina_core.def shows how to
// configure that. For this workshop we implement the same formula in Kotlin so the
// iOS app compiles and runs without needing the compiled .a library.
// The Android JNI bridge (RustBridge.android.kt) calls the real Rust binary.

actual object RustBridge {
    actual fun computeJointAngle(
        ax: Float, ay: Float,
        bx: Float, by: Float,
        cx: Float, cy: Float,
    ): Float {
        val baX = ax - bx; val baY = ay - by
        val bcX = cx - bx; val bcY = cy - by
        val dot = baX * bcX + baY * bcY
        val mag = kotlin.math.sqrt(
            (baX * baX + baY * baY).toDouble() * (bcX * bcX + bcY * bcY).toDouble()
        ).toFloat()
        if (mag < 1e-6f) return 0f
        return (kotlin.math.acos((dot / mag).coerceIn(-1f, 1f).toDouble())
            * (180.0 / kotlin.math.PI)).toFloat()
    }
}
