// This is a simplified version of the geometry that maia_core (~/Work/maia-rs) does
// at its core. In a future milestone, this will be replaced by calling maia_core directly.
//
// 🧩 CHALLENGE 2a — Make this function visible across the FFI boundary
//
// By default Rust functions are private to Rust. Two additions make it callable
// from C — and therefore from Kotlin via JNI:
//   1. `#[no_mangle]`  — stops Rust from renaming the function during compilation
//   2. `pub extern "C"` — makes it public and uses C calling conventions
// 📖 https://doc.rust-lang.org/nomicon/ffi.html#rust-side
//
// JNI naming convention: Java_<package>_<ClassName>_<methodName>
// Dots in the package are replaced by underscores.
// Our Kotlin class is `com.workshop.basics.RustBridge`, method is `computeJointAngle`.
// 📖 https://developer.android.com/training/articles/perf-jni

/// Computes the angle (in degrees) at point B formed by three 2D points A-B-C.
/// Example: A=hip, B=knee, C=ankle → gives the knee flexion angle.
///
/// JNI always passes two implicit pointers before the actual parameters:
/// - _env: pointer to the JNI environment (lets Rust call back into Java if needed)
/// - _obj: pointer to the Kotlin RustBridge object instance
/// We don't use either here, but they must be present to match the JNI calling convention.
fn Java_com_workshop_basics_RustBridge_computeJointAngle(
    _env: *mut std::ffi::c_void,
    _obj: *mut std::ffi::c_void,
    ax: f32,
    ay: f32,
    bx: f32,
    by: f32,
    cx: f32,
    cy: f32,
) -> f32 {
    let ba = (ax - bx, ay - by);
    let bc = (cx - bx, cy - by);
    let dot = ba.0 * bc.0 + ba.1 * bc.1;
    let mag = ((ba.0 * ba.0 + ba.1 * ba.1) * (bc.0 * bc.0 + bc.1 * bc.1)).sqrt();
    if mag < f32::EPSILON {
        return 0.0;
    }
    (dot / mag).clamp(-1.0, 1.0).acos().to_degrees()
}

































// ╔══════════════════════════════════════════════════════════════════╗
// ║                                                                  ║
// ║               ⚠️  SPOILER WARNING — SOLUTIONS BELOW  ⚠️          ║
// ║                                                                  ║
// ║        Scroll past this only after attempting the challenge.     ║
// ║                                                                  ║
// ╚══════════════════════════════════════════════════════════════════╝

// SOLUTION — Challenge 2a:
// Add these two things before `fn`:
//
// #[no_mangle]
// pub extern "C" fn Java_com_workshop_basics_RustBridge_computeJointAngle(
//     ...
// )
