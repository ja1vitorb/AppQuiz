package com.example.appnewquiz.telas // Ou o seu pacote

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField // Campo de texto com borda
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton // Botão que parece texto
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appnewquiz.ui.theme.AppNewQuizTheme // Importe o seu tema, se tiver
import com.example.appnewquiz.ui.theme.AzulClaro
import com.example.appnewquiz.ui.theme.AzulEscuro
import com.example.appnewquiz.ui.theme.Azulbebe
import com.example.appnewquiz.ui.theme.Branco
import com.example.appnewquiz.ui.theme.Purple40


@Composable
fun TelaLoginScreen(
    onLoginSuccess: () -> Unit,
    onSignUpClicked: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }

    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(
            Branco, // Cor inicial (topo) - use a cor exata do seu tema
            AzulClaro   // Cor final (baixo)
        )
    )


    Scaffold (
        // Aplicar o background ao Scaffold
        modifier = Modifier
            .fillMaxSize() // Garante que o Scaffold preencha a tela
            .background(brush = backgroundBrush) // Aplica o degradê
    ){ paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues) // Aplica o padding do Scaffold
                .padding(16.dp), // Adiciona um padding interno para os elementos
            verticalArrangement = Arrangement.Center, // Centraliza verticalmente
            horizontalAlignment = Alignment.CenterHorizontally // Centraliza horizontalmente
        ) {
            Text(
                text = "LOGIN",
                style = MaterialTheme.typography.headlineLarge.copy(
                    // Comece com um estilo base grande
                    color = AzulEscuro, // Use a cor azul do seu Color.kt
                    fontSize = 40.sp, // Defina um tamanho de fonte maior (ajuste conforme necessário)
                    fontWeight = FontWeight.Bold, // Opcional: Deixar em negrito
                )
            )

            Spacer(modifier = Modifier.height(32.dp)) // Espaçador

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("E-mail") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = senha,
                onValueChange = { senha = it },
                label = { Text("Senha") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(), // Para esconder a senha
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    if (email.isNotBlank() && senha.isNotBlank()) {
                        onLoginSuccess()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Azulbebe)
            ) {
                Text("ENTRAR")
            }

            Spacer(modifier = Modifier.height(8.dp))

            TextButton(onClick = onSignUpClicked) {
                Text("Não tem conta? Cadastre-se", color = AzulEscuro)
            }
        }
    }
}

@Preview(showBackground = true, device = "spec:shape=Normal,width=360,height=640,unit=dp")
@Composable
fun TelaLoginScreenPreview() {
    AppNewQuizTheme {
        TelaLoginScreen(
            onLoginSuccess = {
                println("Login bem-sucedido! Navegar para Home")
            },
            onSignUpClicked = {
                println("Cadastrar clicado")
            }
        )
    }
}