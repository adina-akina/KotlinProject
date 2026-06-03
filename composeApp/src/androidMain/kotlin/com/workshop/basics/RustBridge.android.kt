package com.workshop.basics

actual object RustBridge {
    init {
        // 🧩 CHALLENGE 4a — Load the compiled Rust library
        // The file on disk is `jniLibs/arm64-v8a/libakina_core.so`.
        // loadLibrary strips the "lib" prefix and ".so" suffix.
        // 📖 https://developer.android.com/training/articles/perf-jni#loading-libraries
        System.loadLibrary("akina_core")
    }

    // 🧩 CHALLENGE 4b — Declare the Rust function as an external Kotlin function
    // `external` means: the body lives in the native library you just loaded.
    // The Rust function name must follow JNI convention:
    //   Java_<package>_<ClassName>_<methodName>
    // That's why the Rust function has such a long name in lib.rs.
    // 📖 https://developer.android.com/training/articles/perf-jni
    actual external fun computeJointAngle(
        ax: Float, ay: Float,
        bx: Float, by: Float,
        cx: Float, cy: Float,
    ): Float
}
