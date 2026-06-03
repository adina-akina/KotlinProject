package com.workshop.basics

actual object RustBridge {
    init {
        // 🧩 CHALLENGE 2b — Load the compiled Rust library
        // The file on disk is `jniLibs/arm64-v8a/libakina_core.so`.
        // loadLibrary strips the "lib" prefix and ".so" suffix.
        // 📖 https://developer.android.com/training/articles/perf-jni#loading-libraries
        System.loadLibrary("???") // Replace ??? with the correct library name
    }

    // 🧩 CHALLENGE 2c — Declare the Rust function as an external Kotlin function
    // `external` means: the body lives in the native library you just loaded.
    // The function name must exactly match the name in the compiled .so.
    // 📖 https://developer.android.com/training/articles/perf-jni
    actual external fun computeJointAngle(
        ax: Float, ay: Float,
        bx: Float, by: Float,
        cx: Float, cy: Float,
    ): Float
}

































// ╔══════════════════════════════════════════════════════════════════╗
// ║                                                                  ║
// ║               ⚠️  SPOILER WARNING — SOLUTIONS BELOW  ⚠️          ║
// ║                                                                  ║
// ║        Scroll past this only after attempting the challenge.     ║
// ║                                                                  ║
// ╚══════════════════════════════════════════════════════════════════╝

// SOLUTION — Challenge 2b:
//   System.loadLibrary("akina_core")
//   The file is libakina_core.so → strip "lib" and ".so" → "akina_core"

// SOLUTION — Challenge 2c:
//   actual external fun computeJointAngle(
//       ax: Float, ay: Float,
//       bx: Float, by: Float,
//       cx: Float, cy: Float,
//   ): Float
//   (already in place — the key insight is `external` + matching the Rust function name)
