package com.example.dolgozat.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.dolgozat.data.UserRepository
import com.example.dolgozat.data.HabitReposatory

@Composable
fun WelcomeScreen(navController: NavController, name: String) {
    val context = LocalContext.current
    var visible by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }
    var goal by remember { mutableStateOf("") }
    var isDone by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        visible = true
    }
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AnimatedVisibility(visible = visible) {
                Text("Bejelentkezve: asd",
                    style = MaterialTheme.typography.headlineSmall)
            }

            Spacer(Modifier.height(8.dp))
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Szokás: $name")
            Spacer(Modifier.height(8.dp))
            Text("Cél: $goal")
            Spacer(Modifier.height(8.dp))
            Spacer(Modifier.height(12.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(checked = isDone,
                    onCheckedChange = {
                        isDone = it
                    })
                if (isDone)
                    Text("Mai cél teljesítve")
                else
                    Text("Ma még nem teljesítve")
            }
            Button(onClick = {
                navController.navigate("habit")
            }) {Text("Új szokás")}
        }
        }
    }
}