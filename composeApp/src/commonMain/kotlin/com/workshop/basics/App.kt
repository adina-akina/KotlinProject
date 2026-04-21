package com.workshop.basics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.workshop.basics.ui.screens.DashboardTodayScreen
import com.workshop.basics.ui.screens.SessionScreen
import com.workshop.basics.ui.screens.SettingsScreen
import androidx.compose.runtime.collectAsState
import androidx.compose.material3.CircularProgressIndicator
import androidx.lifecycle.viewmodel.compose.viewModel
import com.workshop.basics.network.PatientApi

enum class Screen {
    DashboardToday,
    Settings,
    Session
}

// 🧠 MISSION 4: Native Magic
// Declare an 'expect' function to lock screen orientation
// This is like an Interface for the platforms to implement!
expect fun setScreenOrientation(isLandscape: Boolean)

@Composable
@Preview
fun App() {
    val viewModel = viewModel { PatientViewModel(PatientSDK(PatientApi())) }
    val state by viewModel.state.collectAsState()

    var currentScreen by remember { mutableStateOf(Screen.DashboardToday) }

    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            when (currentScreen) {
                Screen.DashboardToday -> DashboardTodayScreen(
                    onNavigateToSession = { currentScreen = Screen.Session },
                    onNavigateToSettings = { currentScreen = Screen.Settings }
                )

                Screen.Settings -> SettingsScreen(
                    patient = state.patient,
                    onNavigateBack = { currentScreen = Screen.DashboardToday }
                )

                Screen.Session -> SessionScreen(
                    onEndSession = { currentScreen = Screen.DashboardToday }
                )
            }
        }
    }
}

@Composable
fun Playground() {
    // 🏗️ Level 1: The UI Playground
    // Uncomment the exercises below one by one

    // Exercise 1: Flexbox vs. Compose

//   Row(modifier = Modifier.fillMaxSize()) {
//        Text("Item 1", fontSize = 30.sp)
//        Text("Item 2", fontSize = 30.sp)
//        Text("Item 3", fontSize = 30.sp)
//    }


    // Exercise 2: The CSS Mind-Bender
//
//    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
//        Text(
//            text = "Workshop Participant",
//            modifier = Modifier
//                .background(Color.Cyan)
//                .padding(32.dp)
//
//
//
//        )
//    }


    // Exercise 3: Column vs LazyColumn
//   Column(modifier = Modifier.fillMaxSize()){
//       LazyColumn(modifier = Modifier.fillMaxSize()) {
//            items(5000) {
//                index -> Text("User #$index", modifier = Modifier.padding(16.dp))
//            }
//           item{
//                   Text("User #$0", modifier = Modifier.padding(16.dp))
//           }
//       }
//   }
//    LazyColumn(modifier = Modifier.fillMaxSize()) {
//        item{
//        for (i in 1..5000) {
//            Text("User #$i", modifier = Modifier.padding(16.dp))
//        }}
//    }

}

@Composable
fun PatientApp(viewModel: PatientViewModel) {
    // This perfectly maps to a React Hook observing a global store
    val state by viewModel.state.collectAsState()

    if (state.isLoading) {
        CircularProgressIndicator()
    } else if (state.error != null) {
        Text("Error: ${state.error}")
    } else {
        // Render your UI here using state.patient
        Text("Loaded patient: ${state.patient?.firstName}!")
    }
}
