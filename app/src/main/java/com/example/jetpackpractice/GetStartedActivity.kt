package com.example.jetpackpractice

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.jetpackpractice.auth.contract.AuthContract
import com.example.jetpackpractice.auth.model.User
import com.example.jetpackpractice.auth.presenter.AuthPresenter
import com.example.jetpackpractice.auth.repository.AuthRepository
import com.example.jetpackpractice.routes.Routes
import com.example.jetpackpractice.ui.theme.*

@Composable
fun GetStartedScreen(navController: NavController) {
    val context = LocalContext.current

    var isLoading by remember { mutableStateOf(false) }

    val auth = remember { AuthRepository() }

    val view = remember {
        object : AuthContract.View {
            override fun navigate() {

            }

            override fun showLoading() { isLoading = true }
            override fun hideLoading() { isLoading = false }

            override fun userLoadInfo(user: User) {
                Toast.makeText(context, "You are logged in redirecting to home screen", Toast.LENGTH_SHORT).show()
            }

            override fun showError(error: String?) {
                Toast.makeText(context, error ?: "Error", Toast.LENGTH_SHORT).show()
            }
        }
    }

    val presenter = remember { AuthPresenter(view, auth) }

    LaunchedEffect(Unit) {
        view.showLoading()
        presenter.currentUser()?.let {
            view.hideLoading()
            view.navigate()
        } ?: view.hideLoading()
    }

    var isDarkTheme by remember { mutableStateOf(false) }

    JetpackPracticeTheme(darkTheme = isDarkTheme) { backgroundBrush ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(backgroundBrush)
                .padding(horizontal = 10.dp, vertical = 5.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = "Logo",
                    modifier = Modifier.size(96.dp)
                )

                Text(
                    text = "Ethereal",
                    fontSize = h1,
                    fontFamily = Lemonada,
                    fontWeight = FontWeight.Bold,
                    color = PrimarySeven
                )

                Text(
                    text = "Massage",
                    fontSize = h1,
                    fontFamily = Lemonada,
                    fontWeight = FontWeight.Bold,
                    color = PrimarySeven,
                    modifier = Modifier.offset(y = (-32).dp)
                )

                Text(
                    "Relax. Recharge. Repeat.",
                    fontSize = h3,
                    fontFamily = Lemonada,
                    fontWeight = FontWeight.Bold,
                    color = PrimarySeven,
                    modifier = Modifier.offset(y = (-12).dp)
                )

                Spacer(modifier = Modifier.height(180.dp))

                Button(
                    onClick = { navController.navigate("login") },
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimarySeven,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .width(200.dp)
                        .height(50.dp),
                    elevation = ButtonDefaults.elevatedButtonElevation(pressedElevation = 8.dp)
                ) {
                    Text(
                        "Get Started",
                        fontSize = h3,
                        fontFamily = AlegreyaSans,
                        fontWeight = FontWeight.Bold,
                        color = White
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    "Sign In",
                    fontSize = large,
                    fontFamily = AlegreyaSans,
                    fontWeight = FontWeight.Bold,
                    color = PrimarySeven,
                    textDecoration = TextDecoration.Underline,
                    modifier = Modifier.clickable {
                        navController.navigate("login")
                    }
                )
            }

            // Loading overlay
            if (isLoading) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.5f)),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                }
            }
        }
    }

}

