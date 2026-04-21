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
                    viewModel = viewModel,
                    onNavigateBack = { currentScreen = Screen.DashboardToday }
                )

                Screen.Session -> SessionScreen(
                    onEndSession = { currentScreen = Screen.DashboardToday }
                )
            }
        }
    }
}


