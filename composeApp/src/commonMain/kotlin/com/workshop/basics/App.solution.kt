//package com.workshop.basics.solutions
//
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.Surface
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Modifier
//import com.workshop.basics.ui.screens.solutions.DashboardTodayScreenSolution
//import com.workshop.basics.ui.screens.solutions.SessionScreenSolution
//import com.workshop.basics.ui.screens.solutions.SettingsScreenSolution
//
//enum class ScreenSolution {
//    DashboardToday,
//    Settings,
//    Session
//}
//
//expect fun setScreenOrientationSolution(isLandscape: Boolean)
//
//@Composable
//fun AppSolution() {
//    var currentScreen by remember { mutableStateOf(ScreenSolution.DashboardToday) }
//
//    MaterialTheme {
//        Surface(modifier = Modifier.fillMaxSize()) {
//            when (currentScreen) {
//                ScreenSolution.DashboardToday -> DashboardTodayScreenSolution(
//                    onNavigateToSession = { currentScreen = ScreenSolution.Session },
//                    onNavigateToSettings = { currentScreen = ScreenSolution.Settings }
//                )
//
//                ScreenSolution.Settings -> SettingsScreenSolution(
//                    onNavigateBack = { currentScreen = ScreenSolution.DashboardToday }
//                )
//
//                ScreenSolution.Session -> SessionScreenSolution(
//                    onEndSession = { currentScreen = ScreenSolution.DashboardToday }
//                )
//            }
//        }
//    }
//}
