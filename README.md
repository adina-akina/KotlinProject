# 🚀 Kotlin Multiplatform Workshop


**The Strategy:**
* You will use Jetpack Compose, mapping your knowledge of React, Flexbox, and Tailwind to Kotlin's declarative UI framework.
* You will learn some basics from the Kotlin's standard library, writing the core business logic, string manipulation, and unit tests.

Android studio shortcuts:
* Press `Option + Enter` to import missing dependencies
* Press `Command + O` to search for files

---

### 📖 1. The React Developer's Doc Hunting Guide (UI & State)
Search the **[Jetpack Compose](https://developer.android.com/develop/ui/compose/layouts?authuser=1&_gl=1*7wuiq5*_up*MQ..*_ga*MTMzNzYxMjUzMi4xNzczODE5MDg2*_ga_6HH9YJMN9M*czE3NzM4MTkwODYkbzEkZzAkdDE3NzM4MTkwODYkajYwJGwwJGg4NDE5MjkxODE.)** documentation on the Android Developer site.

Here is what to search for based on what you already know:

| When you want to use (React/Web) | Search the Compose Docs for... |
| :--- | :--- |
| `<div className="flex-col">` | **"Compose Column layout"** |
| `<div className="flex-row">` | **"Compose Row layout"** |
| `absolute` or `z-index` | **"Compose Box layout"** |
| `map()` over an array for a list | **"Compose LazyColumn"** |
| `className="..."` / CSS | **"Compose Modifiers"** |
| `useState(0)` | **"Compose State remember"** |
| `useEffect(..., [])` | **"Compose LaunchedEffect"** |
| `useEffect` with a cleanup return | **"Compose DisposableEffect"** |

---

### 📖 2. The Python Developer's Doc Hunting Guide (Logic)
Kotlin reads very much like Python, but with strict typing. Use the official **[Kotlinlang.org](https://kotlinlang.org/docs/basic-syntax.html#read-from-the-standard-input)** documentation to find your syntax.

| When you want to use (Python) | Search the Kotlin Docs for... |
| :--- | :--- |
| `Optional[str]` / Null checking | **"Kotlin Null Safety"** |
| `name or ""` (Default fallback) | **"Kotlin Elvis Operator"** |
| `f"{minutes}:{seconds}"` | **"Kotlin String Templates"** |
| `str(num).zfill(2)` | **"Kotlin padStart"** |
| List Comprehensions | **"Kotlin Collection Mapping"** |
| `lambda x:` | **"Kotlin Lambda Expressions it"** |
| Platform-specific logic | **"Expected and actual declarations"** |

## 🏗️ Level 1: The UI Playground 
*File: `composeApp/src/commonMain/kotlin/.../App.kt`

Before we build the app, let's break some layouts to understand how Compose maps to web development. Uncomment the exercises in the playground one by one:

* **Exercise 1: Flexbox vs. Compose:** Swap the `Box` (Absolute positioning) to a `Column` (Flex-Col) and then a `Row` (Flex-Row)
* **Exercise 2: The CSS Mind-Bender:** In Compose, Modifier order matters! Try placing `.padding()` before `.background()`, and then swap them. Notice how padding *before* a background acts like CSS `margin`!
* **Exercise 3: The "Infinite Height" Crash:** Try putting a scrolling `LazyColumn` inside a `Column` that also scrolls. Watch the app crash (this protects mobile memory!). Fix it by using a single `LazyColumn` with an `item { }` header.

---

## 🧠 Level 2: The Logic Engine
*Files: `Utils.kt` and `UtilsTest.kt`*

We need two utility functions. Open `Utils.kt` to write your logic, and run the tests in `UtilsTest.kt` using the **Green Play Button** in the margin.

### Mission 1: The Initials Generator
Users need an avatar. Write a function `getInitials(firstName: String?, lastName: String?): String`.
* *Hint:* Use Kotlin's `?.` (safe call) and `?: ""` (Elvis operator, like Python's `or ""`).
* **Goal:** Pass the `testGetInitials` suite.

### Mission 2: The Session Timer
The active session needs a digital clock. Write `formatSessionTime(totalSeconds: Int): String`.
* *Hint:* Kotlin uses `/` for integer division and `%` for modulo, just like Python.
* *Hint:* To pad a string with zeros (like Python's `zfill(2)`), use `num.toString().padStart(2, '0')`.
* **Goal:** Pass the `testFormatSessionTime` suite.

---

## 🤝 Level 3: Assembling the App (Cross-Functional)
Time to merge UI and Logic! Go to the UI files and build out the screens.

### 1. Build the Avatar Component(`Settings.kt`)
In your UI code, create an `Avatar` component that takes a `firstName` and `lastName`.
* **React Devs:** Use a `Box` with `.clip(CircleShape)` to make it round.

### 2. The Countdown Timer (`SessionScreen.kt`)
Set up a countdown timer using Compose's `LaunchedEffect` (the equivalent of `useEffect`).

* Pass the ticking `timeLeft` state into the Python developer's `formatSessionTime` function and display it on the screen.

---

## 🪄 Level 4: Native Multiplatform Magic (`expect` / `actual`)
*Files: `commonMain`, `androidMain`, `iosMain`*

Kotlin Multiplatform doesn't use a "bridge" like React Native. It compiles directly to native iOS and Android code. Let's prove it by locking the screen orientation during an active session.


**The Order of Operations:**
1. Open `commonMain/.../App.kt` and uncomment the `expect fun setScreenOrientation()` declaration. Notice the IDE gets mad because the platforms haven't fulfilled the promise yet.
2. Open `androidMain/.../Orientation.kt` and uncomment the `actual` Android implementation.
3. Open `iosMain/.../Orientation.kt` and uncomment the `actual` iOS implementation. The error vanishes!
4. Call `lockScreenOrientation()` when the "Start Session" button is clicked.

🎉 **Congratulations! You just built a truly native, cross-platform mobile app.**
