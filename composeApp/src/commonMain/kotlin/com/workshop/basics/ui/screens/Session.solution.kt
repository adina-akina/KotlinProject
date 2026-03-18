package com.workshop.basics.ui.screens.solutions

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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
// import com.workshop.basics.solutions.setScreenOrientationSolution
import com.workshop.basics.ui.utils.formatSessionTimeSolution
import kotlinx.coroutines.delay

@Composable
fun SessionScreenSolution(onEndSession: () -> Unit) {
    // 🧠 MISSION 4: Native Magic (Solution)
    // DisposableEffect(Unit) {
    //     setScreenOrientationSolution(isLandscape = true)
    //     onDispose {
    //         setScreenOrientationSolution(isLandscape = false)
    //     }
    // }

    // 🧠 MISSION 3: The Countdown Timer (Solution)
    var timeLeft by remember { mutableStateOf(300) }

    LaunchedEffect(Unit) {
        while (timeLeft > 0) {
            delay(1000L)
            timeLeft--
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Active Session (Solution)",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = formatSessionTimeSolution(timeLeft),
            style = MaterialTheme.typography.displayLarge,
            color = if (timeLeft <= 10) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = onEndSession) { Text("End Session") }
    }
}
