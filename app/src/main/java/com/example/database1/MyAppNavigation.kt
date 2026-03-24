package com.example.database1

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.database1.pages.HomePage
import com.example.database1.pages.LoginPage
import com.example.database1.pages.SignupPage

@Composable
fun MyAppNavigation(modifier: Modifier = Modifier, authViewModel: AuthViewModel) {
    val navController = rememberNavController()
    val authStateValue by authViewModel.authState.observeAsState()  // এভাবে by ব্যবহার করুন

    // Handle navigation based on auth state
    LaunchedEffect(authStateValue) {
        when (authStateValue) {
            is AuthState.Authenticated -> {
                navController.navigate("homepage") {
                    popUpTo("login") { inclusive = true }
                    popUpTo("signup") { inclusive = true }
                    launchSingleTop = true
                }
            }
            is AuthState.Unauthenticated -> {
                navController.navigate("login") {
                    popUpTo("homepage") { inclusive = true }
                    launchSingleTop = true
                }
            }
            else -> Unit
        }
    }

    NavHost(
        navController = navController,
        startDestination = if (authStateValue is AuthState.Authenticated) "homepage" else "login",
    ) {
        composable("login") {
            LoginPage(modifier, navController, authViewModel)
        }
        composable("signup") {
            SignupPage(modifier, navController, authViewModel)
        }
        composable("homepage") {
            HomePage(modifier, navController, authViewModel)
        }
    }
}