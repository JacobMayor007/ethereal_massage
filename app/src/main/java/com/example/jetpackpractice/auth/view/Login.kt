package com.example.jetpackpractice.auth.view

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.navigation.NavController
import com.example.jetpackpractice.R
import com.example.jetpackpractice.auth.contract.AuthContract
import com.example.jetpackpractice.auth.model.User
import com.example.jetpackpractice.auth.presenter.AuthPresenter
import com.example.jetpackpractice.auth.repository.AuthRepository
import com.example.jetpackpractice.routes.Routes
import com.example.jetpackpractice.ui.theme.*

@Composable
fun LoginScreen(navController: NavController) {
    val context = LocalContext.current
    val auth = remember { AuthRepository() }
    var isLoading by remember { mutableStateOf(false) }
    val view = remember {
        object : AuthContract.View {
            override fun navigate() {
                navController.navigate(Routes.GetStarted)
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

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    val googleIcon = painterResource(R.drawable.google)
    val facebookIcon = painterResource(R.drawable.facebook)

    val backgroundBrush = remember {
        Brush.verticalGradient(
            colors = listOf(
                Color(0xFFFAF3DB),
                Color(0xFFB9E1CF),
                Color(0xFF9DD8CE)
            )
        )
    }
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .background(backgroundBrush)
                .padding(horizontal = 10.dp, vertical = 5.dp)
                .imePadding()
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(20.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp)
            ) {
                Spacer(modifier = Modifier.height(32.dp))

                // 🔹 Logo
                Image(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = "Logo",
                    modifier = Modifier
                        .size(32.dp)
                        .align(Alignment.CenterHorizontally)
                )

                // 🔹 Titles
                Text(
                    "Sign in to your Account",
                    fontSize = h1,
                    fontFamily = Lemonada,
                    lineHeight = 1.em,
                    fontWeight = FontWeight.Bold,
                    color = PrimarySeven,
                )
                Text(
                    "Enter your email and password to sign in",
                    fontFamily = AlegreyaSans,
                    fontWeight = FontWeight.Medium,
                    color = PrimarySeven,
                    fontSize = large
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 🔹 Input Fields
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    EmailField(email = email, onEmailChange = { email = it })
                    PasswordField(
                        password = password,
                        passwordVisible = passwordVisible,
                        onPasswordChange = { password = it },
                        onVisibilityToggle = { passwordVisible = !passwordVisible }
                    )

                    Text(
                        "Forget your password?",
                        fontFamily = AlegreyaSans,
                        fontWeight = FontWeight.Medium,
                        fontStyle = FontStyle.Italic,
                        modifier = Modifier
                            .align(Alignment.End)
                            .clickable { navController.navigate("get_started") },
                        textDecoration = TextDecoration.Underline,
                        fontSize = normal,
                        color = PrimarySeven
                    )
                }

                // 🔹 Login Button
                Button(
                    onClick = {
                        presenter.login(email, password)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimarySeven,
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        "Log In",
                        fontSize = h5,
                        fontFamily = AlegreyaSans,
                        fontWeight = FontWeight.Bold
                    )
                }

                // 🔹 Divider Row
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    HorizontalDivider(
                        modifier = Modifier.weight(1f),
                        thickness = 1.dp,
                        color = GrayDivider
                    )
                    Text(
                        text = "or",
                        color = Gray,
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )
                    HorizontalDivider(
                        modifier = Modifier.weight(1f),
                        thickness = 1.dp,
                        color = GrayDivider
                    )
                }

                // 🔹 Social Buttons
                SocialButton(
                    iconRes = googleIcon,
                    text = "Continue with Google",
                    onClick = {
                        Toast.makeText(context, "Google Authentication", Toast.LENGTH_SHORT).show()
                    }
                )

                SocialButton(
                    iconRes = facebookIcon,
                    text = "Continue with Facebook",
                    onClick = {
                        Toast.makeText(context, "Facebook Authentication", Toast.LENGTH_SHORT).show()
                    }
                )
            }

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


@Composable
fun EmailField(email: String, onEmailChange: (String) -> Unit) {
    OutlinedTextField(
        value = email,
        onValueChange = onEmailChange,
        modifier = Modifier.fillMaxWidth(),
        placeholder = {
            Text(
                "Enter your email",
                fontSize = small,
                fontFamily = AlegreyaSans,
                fontWeight = FontWeight.Medium,
                color = PrimarySeven
            )
        },
        shape = RoundedCornerShape(8.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = PrimarySix,
            unfocusedContainerColor = PrimarySix,
            focusedBorderColor = Color.Transparent,
            unfocusedBorderColor = Color.Transparent
        ),
        textStyle = androidx.compose.ui.text.TextStyle(
            fontSize = normal,
            fontFamily = AlegreyaSans,
            color = Black
        ),
        singleLine = true
    )
}

@Composable
fun PasswordField(
    password: String,
    passwordVisible: Boolean,
    onPasswordChange: (String) -> Unit,
    onVisibilityToggle: () -> Unit
) {
    OutlinedTextField(
        value = password,
        onValueChange = onPasswordChange,
        modifier = Modifier.fillMaxWidth(),
        placeholder = {
            Text(
                "Enter your password",
                fontSize = small,
                fontFamily = AlegreyaSans,
                fontWeight = FontWeight.Medium,
                color = PrimarySeven
            )
        },
        shape = RoundedCornerShape(8.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = PrimarySix,
            unfocusedContainerColor = PrimarySix,
            focusedBorderColor = Color.Transparent,
            unfocusedBorderColor = Color.Transparent
        ),
        textStyle = androidx.compose.ui.text.TextStyle(
            fontSize = normal,
            fontFamily = AlegreyaSans,
            color = Black
        ),
        singleLine = true,
        trailingIcon = {
            IconButton(onClick = onVisibilityToggle) {
                Icon(
                    imageVector = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                    contentDescription = if (passwordVisible) "Hide password" else "Show password",
                    tint = PrimarySeven
                )
            }
        },
        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation()
    )
}

@Composable
fun SocialButton(iconRes: Painter, text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = White,
            contentColor = Black
        ),
        elevation = ButtonDefaults.elevatedButtonElevation(pressedElevation = 8.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Image(
                painter = iconRes,
                contentDescription = text,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text,
                fontSize = large,
                fontFamily = AlegreyaSans,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

