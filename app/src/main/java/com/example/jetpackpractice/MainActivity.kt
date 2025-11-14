package com.example.jetpackpractice


import android.os.Bundle

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.jetpackpractice.auth.view.LoginScreen
import com.example.jetpackpractice.auth.view.RegisterScreen

class MainActivity : ComponentActivity() {



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController =  rememberNavController()
            NavHost(navController = navController, startDestination = "get_started", builder={
                composable("get_started") {
                    GetStartedScreen(navController)
                }
                composable("login") {
                    LoginScreen(navController)
                }
                composable ("register"){
                    RegisterScreen(navController)
                }
            })
        }
    }
}

