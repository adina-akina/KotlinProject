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

@Composable
fun SettingsScreen(viewModel: PatientViewModel, onNavigateBack: () -> Unit) {
    val state by viewModel.state.collectAsState()
    
    // 🧠 WORKSHOP CHALLENGE 3: Swipe to Refresh
    // 1. Wrap your main UI content inside Compose Material 3's PullToRefreshBox
    // 2. Hook the isRefreshing parameter strictly to the ViewModel's state (e.g., isRefreshing = state is PatientScreenState.Loading)
    // 3. Hook the "pull" action (onRefresh) directly back into the viewModel.loadPatient() function you just built in Challenge 2!
    
    Column (
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            text = "Settings Page",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 🧠 WORKSHOP CHALLENGE 1 - PART B: State Machine
        // Replace this static Avatar with an exhaustive when(state) { ... } block!
        // is PatientScreenState.Loading -> CircularProgressIndicator()
        // is PatientScreenState.Error -> Text("Error: ${state.message}")
        // is PatientScreenState.Success -> Avatar(state.patient)
        
        Avatar(
            firstName = "Erin",
            lastName = "Smith"
        )
        Button(onClick = onNavigateBack) { Text("Back to Dashboard") }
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
