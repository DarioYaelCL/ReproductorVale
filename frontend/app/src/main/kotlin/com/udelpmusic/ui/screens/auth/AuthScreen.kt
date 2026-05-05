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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "🎵 Udelp Music 🎵",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = PastelPrimary,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Text(
                text = "Donde la música suena bonito\ny el Wi-Fi no falla (esperemos) 🤞",
                fontSize = 14.sp,
                color = PastelTextSecondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 48.dp)
            )

            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Tu nombre artístico 🎤") },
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

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("La contraseña secreta 🔐") },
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
                onClick = { viewModel.login(username, password) },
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
                    Text("¡DÉJAME ENTRAR! 🚀", fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Prometemos no juzgar tu playlist 😏",
                fontSize = 12.sp,
                color = PastelTextSecondary.copy(alpha = 0.7f),
                textAlign = TextAlign.Center
            )
        }
    }
}
