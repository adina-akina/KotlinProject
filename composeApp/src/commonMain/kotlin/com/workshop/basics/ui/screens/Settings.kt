package com.workshop.basics.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.workshop.basics.ui.utils.getInitials
import com.workshop.basics.entity.Patient

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.workshop.basics.PatientViewModel

import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.material3.ExperimentalMaterial3Api
import com.workshop.basics.PatientScreenState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(viewModel: PatientViewModel, onNavigateBack: () -> Unit) {
    val state by viewModel.state.collectAsState()
    val isRefreshing = state is PatientScreenState.Loading
    
    // 🧠 WORKSHOP CHALLENGE 3: Swipe to Refresh Solution
    PullToRefreshBox(
        isRefreshing = isRefreshing,
        onRefresh = { viewModel.loadPatient() },
        modifier = Modifier.fillMaxSize()
    ) {
        Column (
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
        Text(
            text = "Settings Page",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 🧠 WORKSHOP CHALLENGE 1 - PART B: State Machine Solution
        when (state) {
            is PatientScreenState.Idle -> {}
            is PatientScreenState.Loading -> CircularProgressIndicator()
            is PatientScreenState.Error -> Text("Error: ${(state as PatientScreenState.Error).message}")
            is PatientScreenState.Success -> {
                val patient = (state as PatientScreenState.Success).patient
                Avatar(
                    firstName = patient.firstName,
                    lastName = patient.lastName
                )
            }
        }
        Button(onClick = onNavigateBack) { Text("Back to Dashboard") }
        }
    }
}


@Composable
fun Avatar(
    firstName: String?,
    lastName: String?,
    imageUrl: String? = null,
    size: Dp = 48.dp,
    backgroundColor: Color = Color.hsl(100f, 0.8f, 0.3f),
    textColor: Color = Color.White,
    modifier: Modifier = Modifier
) {
    
    // TODO: Implementation goes here

    val initials = getInitials(firstName, lastName)

    Box(modifier = modifier.clip(CircleShape).background(backgroundColor).size(size).padding(8.dp),
       contentAlignment = Alignment.Center){
       Text( text = initials)
    }


}
