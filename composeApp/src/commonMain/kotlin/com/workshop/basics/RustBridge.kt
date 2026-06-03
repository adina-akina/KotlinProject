package com.workshop.basics

// The shared contract for calling our Rust geometry library.
// Android uses JNI (System.loadLibrary + external fun).
// iOS uses Kotlin/Native cinterop (when fully wired up).
// Neither implementation is visible here — that's the point of expect/actual.
expect object RustBridge {
    fun computeJointAngle(
        ax: Float, ay: Float,
        bx: Float, by: Float,
        cx: Float, cy: Float,
    ): Float
}
