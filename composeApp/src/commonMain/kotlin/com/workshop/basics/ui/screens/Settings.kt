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

@Composable
fun SettingsScreen(patient: Patient? = null, onNavigateBack: () -> Unit) {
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

        // 🧠 MISSION 3: Build the Avatar Component
        // Once implemented, uncomment the line below to test it!
        Avatar(
            firstName = patient?.firstName ?: "Erin",
            lastName = patient?.lastName ?: "Smith"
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
    // 🧠 MISSION 3: Build the Avatar Component
    // 1. Call your logic function to get initials
    // 2. Use a Box as a container (like <div class="rounded-full">)
    // 3. Display the initials inside the Box
    
    // TODO: Implementation goes here

    val initials = getInitials(firstName, lastName)

    Box(modifier = modifier.clip(CircleShape).background(backgroundColor).size(size).padding(8.dp),
       contentAlignment = Alignment.Center){
       Text( text = initials)
    }


}
