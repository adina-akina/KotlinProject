package com.workshop.basics.ui.screens.solutions

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.workshop.basics.ui.utils.getInitialsSolution

@Composable
fun SettingsScreenSolution(onNavigateBack: () -> Unit) {
    Column (
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text("Settings Page (Solution)")

        AvatarSolution("Erin", "Smith")

        Button(onClick = onNavigateBack) { Text("Back to Dashboard") }
    }
}

@Composable
fun AvatarSolution(
    firstName: String?,
    lastName: String?,
    imageUrl: String? = null,
    size: Dp = 48.dp,
    backgroundColor: Color = Color.hsl(210f, 0.8f, 0.3f),
    textColor: Color = Color.White,
    modifier: Modifier = Modifier
) {
    val initials = getInitialsSolution(firstName, lastName)

    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(backgroundColor),
        contentAlignment = Alignment.Center
    ) {
        if (imageUrl != null) {
            Text("IMG", color = Color.Gray)
        } else {
            Text(
                text = initials,
                color = textColor,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
