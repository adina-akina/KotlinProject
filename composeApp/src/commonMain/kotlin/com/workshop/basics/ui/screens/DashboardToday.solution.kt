package com.workshop.basics.ui.screens.solutions

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class UserSolution(val firstName: String, val lastName: String)

val dummyUsersSolution = listOf(
    UserSolution("Erin", "Smith"),
    UserSolution("John", "Doe"),
    UserSolution("Alice", "Johnson"),
    UserSolution("Bob", "Brown"),
    UserSolution("Charlie", "Davis"),
    UserSolution("Diana", "Evans"),
    UserSolution("Ethan", "Frank"),
    UserSolution("Fiona", "Garcia"),
    UserSolution("George", "Harris"),
    UserSolution("Hannah", "Ivy")
)

@Composable
fun DashboardTodayScreenSolution(
    onNavigateToSession: () -> Unit,
    onNavigateToSettings: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = "Today's Dashboard (Solution)",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = onNavigateToSession, modifier = Modifier.weight(1f)) {
                Text("Start Session")
            }
            Button(onClick = onNavigateToSettings, modifier = Modifier.weight(1f)) {
                Text("Profile Settings")
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(top = 16.dp)
        ) {
            items(dummyUsersSolution) { user ->
                UserRowSolution(user)
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
            }
        }
    }
}

@Composable
fun UserRowSolution(user: UserSolution) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AvatarSolution(firstName = user.firstName, lastName = user.lastName)
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = "${user.firstName} ${user.lastName}",
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
