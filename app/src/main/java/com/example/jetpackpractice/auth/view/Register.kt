package com.example.jetpackpractice.auth.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.jetpackpractice.routes.Routes

@Composable
fun RegisterScreen(navController: NavController){
    Column { Text(text = "Go to Login Screen", Modifier.clickable(enabled = true,
        onClick = { navController.navigate(Routes.Login)}))
    }
}