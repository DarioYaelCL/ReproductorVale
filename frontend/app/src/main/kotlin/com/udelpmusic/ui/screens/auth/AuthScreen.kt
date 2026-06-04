package com.udelpmusic.ui.screens.auth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.udelpmusic.ui.navigation.Screen
import com.udelpmusic.ui.theme.*

@Composable
fun AuthScreen(
    navController: NavController,
    viewModel: AuthViewModel = hiltViewModel()
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var isLogin by remember { mutableStateOf(true) }
    var isEnglish by remember { mutableStateOf(false) }
    val state by viewModel.state.collectAsState()

    LaunchedEffect(state) {
        if (state is AuthState.Success) {
            navController.navigate(Screen.Home.route) {
                popUpTo(Screen.Auth.route) { inclusive = true }
            }
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = PastelBackground
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Botón de idioma en la esquina superior derecha
            TextButton(
                onClick = { isEnglish = !isEnglish },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
            ) {
                Text(
                    text = if (isEnglish) "🌐 ES" else "🌐 EN",
                    color = PastelPrimary,
                    fontWeight = FontWeight.Bold
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = if (isEnglish) "🎵 Udelp Music 🎵" else "🎵 Udelp Music 🎵",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = PastelPrimary,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Text(
                    text = if (isEnglish)
                        "Where music sounds good\nand WiFi doesn't fail (hopefully) 🤞"
                    else
                        "Donde la música suena bonito\ny el Wi-Fi no falla (esperemos) 🤞",
                    fontSize = 14.sp,
                    color = PastelTextSecondary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(bottom = 48.dp)
                )

                OutlinedTextField(
                    value = username,
                    onValueChange = { username = it },
                    label = { Text(if (isEnglish) "Your artist name 🎤" else "Tu nombre artístico 🎤") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PastelPrimary,
                        unfocusedBorderColor = PastelPrimary.copy(alpha = 0.5f),
                        focusedLabelColor = PastelPrimary,
                        cursorColor = PastelPrimary
                    )
                )

            Spacer(modifier = Modifier.height(16.dp))

                if (!isLogin) {
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text(if (isEnglish) "Your email 📧" else "Tu correo electrónico 📧") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PastelPrimary,
                            unfocusedBorderColor = PastelPrimary.copy(alpha = 0.5f),
                            focusedLabelColor = PastelPrimary,
                            cursorColor = PastelPrimary
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                }

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text(if (isEnglish) "Secret password 🔐" else "La contraseña secreta 🔐") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PastelPrimary,
                        unfocusedBorderColor = PastelPrimary.copy(alpha = 0.5f),
                        focusedLabelColor = PastelPrimary,
                        cursorColor = PastelPrimary
                    )
                )

            Spacer(modifier = Modifier.height(32.dp))

                if (state is AuthState.Error) {
                    Text(
                        text = (state as AuthState.Error).message,
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                }

                Button(
                    onClick = {
                        if (isLogin) {
                            viewModel.login(username, password)
                        } else {
                            viewModel.register(username, email, password)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    enabled = state !is AuthState.Loading,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PastelPrimary,
                        contentColor = PastelOnPrimary
                    ),
                    shape = MaterialTheme.shapes.medium
                ) {
                    if (state is AuthState.Loading) {
                        CircularProgressIndicator(
                            color = PastelOnPrimary,
                            modifier = Modifier.size(24.dp)
                        )
                    } else {
                        Text(
                            if (isLogin)
                                if (isEnglish) "LET ME IN! 🚀" else "¡DÉJAME ENTRAR! 🚀"
                            else
                                if (isEnglish) "CREATE MY ACCOUNT! 🎉" else "¡CREAR MI CUENTA! 🎉",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                TextButton(onClick = { isLogin = !isLogin }) {
                    Text(
                        text = if (isLogin)
                            if (isEnglish) "No account? Register here" else "¿No tienes cuenta? Regístrate aquí"
                        else
                            if (isEnglish) "Already have an account? Sign in" else "¿Ya tienes cuenta? Inicia sesión",
                        color = PastelPrimary
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (isEnglish) "We promise not to judge your playlist 😏" else "Prometemos no juzgar tu playlist 😏",
                    fontSize = 12.sp,
                    color = PastelTextSecondary.copy(alpha = 0.7f),
                    textAlign = TextAlign.Center
                )
            } // end Column
        } // end Box
    } // end Surface
}
