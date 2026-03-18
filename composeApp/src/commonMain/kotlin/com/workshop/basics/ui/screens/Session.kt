package com.workshop.basics.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
//import com.workshop.basics.setScreenOrientation

@Composable
fun SessionScreen(onEndSession: () -> Unit) {
    // 🧠 MISSION 4: Native Magic
    // Use DisposableEffect to lock orientation to landscape
    // Hint: Use setScreenOrientation()
    // Goal: Screen rotates to landscape when entering this screen and back to portrait when leaving
    
//     DisposableEffect(Unit) {
//         ...
//         onDispose {
//            ...
//         }
//     }

    // 🧠 MISSION 3: The Countdown Timer
    // Below there is a state variable 'timeLeft' starting at 300 seconds
    // Use LaunchedEffect(Unit) to decrement it every 1 second
    // Hint: Use delay(1000L)
    
    var timeLeft by remember { mutableStateOf(300) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Active Session",
            style = MaterialTheme.typography.headlineMedium
        )
        
        Spacer(modifier = Modifier.height(16.dp))

        // Display the formatted time here!
        // Text(text = formatSessionTime(timeLeft), ...)

        Button(onClick = onEndSession) { Text("End Session") }
    }
}
