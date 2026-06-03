#ifndef AKINA_CORE_H
#define AKINA_CORE_H

// C header for iOS cinterop (Kotlin/Native).
// On iOS, instead of JNI, we use Kotlin/Native's cinterop mechanism to call Rust.
// The .def file at composeApp/src/iosMain/interop/akina_core.def references this header.
float compute_joint_angle(float ax, float ay, float bx, float by, float cx, float cy);

#endif
