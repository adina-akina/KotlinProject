# Kotlin Multiplatform Workshop 3
## The Platform Bridge — Camera & Rust FFI (Foreign Function Interface)

This workshop builds directly on top of Workshop 2. The Session screen already has a landscape lock and a countdown timer. Today we add a live camera feed and connect Kotlin to a Rust library for the first time.

**By the end of this session you will have:**
- A live camera preview running natively on Android from a single `expect/actual` declaration
- A Rust function compiled to a native binary (`.so` — Shared Object file) and called from Kotlin via JNI (Java Native Interface)
- A draggable joint angle overlay whose angle label is computed by Rust in real time



## ⚙️ Setup Before You Start

**1. Change the emulator camera to your webcam**

The Android emulator defaults to a virtual scene camera. To see a real video feed:
1. Open **Device Manager** in Android Studio
2. Click the **pencil (Edit)** icon next to your emulator
3. Click **Show Advanced Settings**
4. Under **Camera**, change **Front** from `Emulated` to `Webcam`
5. Save → restart the emulator

**2. iOS Simulator**

The iOS Simulator has no camera hardware. The camera preview will show nothing but the Rust angle overlay and drag gesture work normally.

**3. Install the Android NDK**

The NDK (Native Development Kit) is required to compile Rust for Android. Even if you are not recompiling the Rust library yourself, Android Studio needs it to build the project.

1. Open **Android Studio**
2. Go to **Tools → SDK Manager** (or click the SDK Manager icon in the toolbar)
3. Select the **SDK Tools** tab
4. Find **NDK (Side by side)** in the list
5. Check the box next to it
6. Click **Apply** in the bottom right corner
7. Confirm the download when prompted → click **OK**

**4. Check cargo-ndk is installed**

`cargo-ndk` is the tool that compiles Rust for Android targets. Run the following to check:

```bash
cargo ndk --version
```

If the command is not found, install it:

```bash
cargo install cargo-ndk
```

**5. Recompile the Rust library (optional)**

The compiled `libakina_core.so` is already included in `jniLibs/arm64-v8a/` — you do not need to recompile it to run the challenges. If you make changes to `rust/akina_core/src/lib.rs` and want to rebuild:

```bash
# Add the Android ARM64 target if not already installed
rustup target add aarch64-linux-android

# Compile from the rust/akina_core directory
cargo ndk -t arm64-v8a -o ../../composeApp/src/androidMain/jniLibs build --release
```

---

## 📖 Essential References

**KMP Mechanism:**
* **Expect and Actual Declarations** (how KMP bridges platform-specific code). [Docs Here](https://kotlinlang.org/docs/multiplatform-expect-actual.html)

**Android Camera:**
* **CameraX Preview Guide** (ProcessCameraProvider, Preview, SurfaceProvider). [Docs Here](https://developer.android.com/training/camerax/preview)
* **CameraSelector** (DEFAULT_FRONT_CAMERA, DEFAULT_BACK_CAMERA). [Docs Here](https://developer.android.com/reference/androidx/camera/core/CameraSelector)

**iOS Camera:**
* **AVCaptureDevice** (defaultDeviceWithMediaType, requestAccessForMediaType). [Docs Here](https://developer.apple.com/documentation/avfoundation/avcapturedevice)
* **AVCaptureVideoPreviewLayer** (videoGravity, frame). [Docs Here](https://developer.apple.com/documentation/avfoundation/avcapturevideopreviewlayer)

**Rust FFI:**
* **Rust Nomicon — FFI** (the two things that make a Rust function callable from C). [Docs Here](https://doc.rust-lang.org/nomicon/ffi.html#rust-side)
* **Android JNI Tips** (System.loadLibrary, external fun, naming convention). [Docs Here](https://developer.android.com/training/articles/perf-jni)

**Compose:**
* **State in Compose** (remember, remember(key), mutableStateOf). [Docs Here](https://developer.android.com/develop/ui/compose/state)
* **Drawing in Compose Canvas** (drawLine, drawCircle, drawText). [Docs Here](https://developer.android.com/develop/ui/compose/graphics/draw/overview)

---

## 📷 Challenge 1: Android Camera Preview

**Objective:** Show a live camera feed on the Session screen using CameraX. `AndroidView` is the Compose escape hatch for legacy Android Views — the same idea as dropping a raw `<video>` element into a React component.

**File:** `androidMain/camera/CameraPreview.android.kt`

**Your Task:**
1. Look for `🧩 CHALLENGE 1a`. Connect the `Preview` object to the `PreviewView` so it knows where to render frames. `PreviewView` exposes a property for this.
2. Look for `🧩 CHALLENGE 1b`. Choose the camera that faces the user. `CameraSelector` has a built-in constant for this.
3. Look for `🧩 CHALLENGE 1c`. Bind the preview and selector to the lifecycle. `bindToLifecycle` takes three arguments — always call `unbindAll()` first.

📖 **Key doc page:** [CameraX Preview Guide](https://developer.android.com/training/camerax/preview)

> ⚠️ **Gotcha:** The `addListener` callback runs asynchronously. `cameraProviderFuture.get()` inside the callback is safe — outside it would block the main thread.

---

## 🍎 iOS Camera Preview — Pre-implemented

The iOS camera implementation is provided for you in `iosMain/camera/CameraPreview.ios.kt`. You do not need to write it — read through it after Challenge 1 to see how the same `expect fun CameraPreview()` produces a completely different 50-line implementation using AVFoundation (Apple's Audio Video Foundation framework).

Key things to notice when reading it:
- `UIKitView` is the iOS equivalent of Android's `AndroidView` — both are Compose escape hatches to drop native views into a Compose layout
- `AVCaptureSession` → `AVCaptureDeviceInput` → `AVCaptureVideoPreviewLayer` → `UIView.layer` is the AVFoundation pipeline, equivalent to CameraX's `ProcessCameraProvider` → `Preview` → `PreviewView`
- The `inputAdded` guard prevents a crash on the iOS Simulator, which has no camera hardware

📖 **For reference:** [AVCaptureDevice](https://developer.apple.com/documentation/avfoundation/avcapturedevice) · [AVCaptureVideoPreviewLayer](https://developer.apple.com/documentation/avfoundation/avcapturevideopreviewlayer)

---

## 🦀 Challenge 2: Rust FFI Bridge

**Objective:** Call a Rust function from Kotlin. The Rust library is already compiled — your job is to open the FFI boundary on the Rust side and declare the bridge on the Kotlin side.

**Web mapping:** In `akina-care`, `invoke("grant_camera_access")` crosses from TypeScript into Rust via Tauri. This is the same idea — Kotlin saying "run this Rust function" — without the Tauri middleman.

### Part A — Understanding the Rust side (conceptual)

**File:** `rust/akina_core/src/lib.rs`

> 📌 **Important:** The `.so` file is **pre-compiled** and already included in `jniLibs/arm64-v8a/`. Changes you make to `lib.rs` here will **not** affect the running app — you would need to recompile the Rust library for that (see Setup step 5). This part is purely for understanding *what was done* to produce the binary you are using.

**Your Task:** Look for `🧩 CHALLENGE 2a`. Two additions on the same line make a Rust function visible across the FFI boundary:
1. An attribute that stops Rust from renaming the function during compilation
2. A keyword that switches the function to C calling conventions

The function name follows JNI convention: `Java_<package>_<ClassName>_<methodName>` (dots replaced by underscores). Walk through `Java_com_workshop_basics_RustBridge_computeJointAngle` piece by piece — it is a naming convention, not magic.

📖 **Key doc page:** [Rust Nomicon — FFI](https://doc.rust-lang.org/nomicon/ffi.html#rust-side)

### Part B — The Kotlin bridge (this is what actually runs)

**File:** `androidMain/RustBridge.android.kt`

> 📌 **This is the part that wires things up at runtime.** The pre-compiled `.so` already exports the function correctly. Your job here is to tell Kotlin where to find it and how to call it.

**Your Task:**
1. Look for `🧩 CHALLENGE 2b`. Fill in the library name for `System.loadLibrary`. The file on disk is `libakina_core.so` — `loadLibrary` strips the `lib` prefix and `.so` suffix.
2. Look for `🧩 CHALLENGE 2c`. Declare the Rust function with the `external` keyword. The function name here must exactly match the name in the pre-compiled `.so`.

📖 **Key doc page:** [Android JNI Tips](https://developer.android.com/training/articles/perf-jni)

> ⚠️ **Gotcha (JNI implicit parameters):** JNI always passes two hidden pointers first — a pointer to the JVM (Java Virtual Machine) environment and a pointer to the calling object. They must appear in the Rust function signature as `*mut std::ffi::c_void` even if you don't use them, or the stack will be corrupted.

---

## 🎯 Challenge 3: Draggable Joint Angle Overlay

**Objective:** Draw three dots on the camera feed representing a simplified leg (Hip → Knee → Ankle). The middle dot is draggable — dragging it calls the Rust bridge and updates the angle label in real time.

**File:** `commonMain/ui/screens/Session.kt` — `AngleOverlay` composable

**Your Task:**
1. Look for `🧩 CHALLENGE 3a`. Every time `kneePosition` changes, recompute the angle by calling `RustBridge.computeJointAngle(...)`. Use `remember(key) { }` — without the key the angle is computed once and never updates.
2. Look for `🧩 CHALLENGE 3b`. Display the angle as a `Text` composable inside the `Box`, positioned with `offset { IntOffset(x, y) }` in pixel space to follow the knee dot.

📖 **Key doc pages:** [State in Compose](https://developer.android.com/develop/ui/compose/state) · [Drawing in Canvas](https://developer.android.com/develop/ui/compose/graphics/draw/overview)

> 💡 **Connection to Workshop 2:** You already know `remember { mutableStateOf(300) }` from the countdown timer. `remember(key) { }` is the same idea — the key argument makes the block re-execute whenever the key changes. Without it, the angle would be stuck at its initial value no matter how much you drag.

---

## 🔗 How it all connects

After all three challenges the Session screen does this:

```
Camera feed (Challenge 1 + pre-impl.)  →  CameraX / AVFoundation via expect/actual
Drag gesture                            →  Compose pointerInput + mutableStateOf
Angle computation (Challenge 2)        →  libakina_core.so via JNI (RustBridge)
Angle display (Challenge 3)            →  remember(key) + Text composable overlay
```

The `SessionScreen` in `commonMain` calls `CameraPreview()` and `RustBridge.computeJointAngle()` without knowing which platform it is on. Both are `expect` declarations — the platform details are entirely hidden.


---

## 📚 Glossary

| Acronym | Stands for | What it is |
|---|---|---|
| **FFI** | Foreign Function Interface | A mechanism that lets code written in one language directly call code written in another language. |
| **JNI** | Java Native Interface | Android's implementation of FFI. The protocol that lets Kotlin/Java code call native compiled code (C, C++, Rust) packaged as a `.so` library. |
| **NDK** | Native Development Kit | Google's toolchain for compiling C, C++, and Rust code for Android devices. Required even if you are not writing C/C++ yourself — it provides the cross-compiler that targets Android ARM hardware. |
| **SDK** | Software Development Kit | A collection of tools for building software on a specific platform. "Android SDK" refers to the tools Android Studio uses to build and deploy Android apps. "SDK Manager" is where you install those tools. |
| **ABI** | Application Binary Interface | The low-level contract defining how compiled functions call each other — data layout, calling conventions, register usage. `arm64-v8a` is an Android ABI name for 64-bit ARM processors (used by all modern Android phones and Apple Silicon emulators). |
| **JVM** | Java Virtual Machine | The runtime environment that executes Kotlin and Java code on Android. Kotlin compiles to JVM bytecode, which Android Runtime (ART) then runs. |
| **AVFoundation** | Audio Video Foundation | Apple's framework for working with camera, microphone, and media on iOS and macOS. The equivalent of Android's CameraX but lower-level — you wire the pipeline manually. |
| **ObjC** | Objective-C | Apple's older programming language for iOS/macOS, predating Swift. Some iOS APIs still surface Objective-C types and exceptions, which is why you occasionally see `ObjCObjectVar` or "ObjC exception" in Kotlin/Native iOS code. |
| **BLE** | Bluetooth Low Energy | A short-range wireless protocol optimised for low power consumption. Mentioned in the HEIDI SDK context — their Rust core implements the BLE proximity protocol for transmitting digital credentials between phones. |
| **FFI boundary** | — | The dividing line between two languages at an FFI call. Crossing it has a small cost and no safety guarantees — both sides must agree on types and memory ownership manually. |
| **.so** | Shared Object | The Linux/Android equivalent of a Windows `.dll`. A compiled native library loaded at runtime via `System.loadLibrary`. |
| **.a** | Static Archive | A compiled native library linked directly into the app binary at build time (used on iOS instead of `.so`). |

---