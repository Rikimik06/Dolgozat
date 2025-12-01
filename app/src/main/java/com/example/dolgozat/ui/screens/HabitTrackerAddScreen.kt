package com.example.dolgozat.ui.screens

import android.widget.CheckBox
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.dolgozat.data.HabitReposatory
import com.example.dolgozat.data.User
import com.example.dolgozat.data.UserRepository
import java.net.PasswordAuthentication

@Composable
fun HabitTackerAddScreen(navController: NavController) {
    val context = LocalContext.current
    var name by remember { mutableStateOf("") }
    var goal by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }
    var isDone by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Szokás szerkesztése", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))
        TextField(
            value = name,
            onValueChange = { name = it},
            label = {Text("Név")},
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))
        TextField(
            value = goal,
            onValueChange = {goal = it},
            label = {Text("Cél")},
            modifier = Modifier.fillMaxWidth()
        )


        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                val habit = HabitReposatory.saveHabit(context)
                val user = UserRepository.loadUser(context)
                if (name != null && name == habit?.name && goal == habit.goal){
                    navController.navigate("welcome/${user?.email}")
                } else {
                    error = "Hibás név vagy cél"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Mentés")
        }

        Spacer(Modifier.height(8.dp))
    }
}