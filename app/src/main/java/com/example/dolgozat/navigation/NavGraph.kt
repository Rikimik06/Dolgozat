package com.example.dolgozat.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.dolgozat.data.UserRepository
import com.example.dolgozat.ui.screens.HabitTackerAddScreen
import com.example.dolgozat.ui.screens.LoginScreen
import com.example.dolgozat.ui.screens.WelcomeScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val context = LocalContext.current

    val user = UserRepository.loadUser(context)
    val remembered = UserRepository.isRemembered(context)
    val startDestination =
        if (user != null && remembered) "welcome/${user
            .email}" else "login"

    NavHost(navController, startDestination = startDestination){
        composable("login") { LoginScreen(navController) }
        composable( "welcome/{email}") {
                backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: ""
            WelcomeScreen(navController, email)
        }
        composable("habit") { HabitTackerAddScreen(navController) }
    }
}