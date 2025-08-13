package com.example.appnewquiz.telas // Ou o seu pacote

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
// import androidx.compose.foundation.layout.size // Não é mais necessário para o FAB
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button // Usaremos Button normal
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
// import androidx.compose.material3.FloatingActionButton // Não vamos mais usar FAB
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appnewquiz.ui.theme.AppNewQuizTheme
import com.example.appnewquiz.ui.theme.AzulClaro
import com.example.appnewquiz.ui.theme.Branco
import com.example.appnewquiz.ui.theme.Azulbebe
import com.example.appnewquiz.ui.theme.AzulEscuro

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaCadastroScreen(
    onNavigateBack: () -> Unit,
    onSignUpComplete: (String, String) -> Unit
) {
    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var confirmarSenha by remember { mutableStateOf("") }

    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(AzulClaro, Branco)
    )

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = backgroundBrush)
    ) { paddingValuesOriginalScaffold ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValuesOriginalScaffold)
        ) {
            // Botão normal para Voltar, posicionado no canto superior esquerdo
            Button(
                onClick = onNavigateBack,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(start = 16.dp, top = 16.dp), // Padding para afastar das bordas
                colors = ButtonDefaults.buttonColors(
                    containerColor = Azulbebe, // Cor de fundo do botão
                    contentColor = Color.White    // Cor do ícone/texto dentro do botão
                )
                // Se quiser que o botão seja menor, pode adicionar .height() e .width()
                // ou usar um IconButton se for apenas um ícone.
                // Exemplo de tamanho menor: .height(48.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Voltar"
                )
                // Se quiser texto ao invés de ícone:
                // Text("Voltar")
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
                    // Ajustar o padding superior para o conteúdo não ficar sob o botão de voltar
                    // e ainda ter espaço para o título.
                    .padding(top = 80.dp, bottom = 16.dp), // Ajuste este valor conforme necessário
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "CADASTRAR",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 40.sp,
                        color = AzulEscuro
                    ),
                    modifier = Modifier.padding(bottom = 32.dp)
                )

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
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = confirmarSenha,
                    onValueChange = { confirmarSenha = it },
                    label = { Text("Confirmar Senha") },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    isError = senha != confirmarSenha && confirmarSenha.isNotEmpty(),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                if (senha != confirmarSenha && confirmarSenha.isNotEmpty()) {
                    Text(
                        text = "As senhas não coincidem.",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = {
                        if (senha == confirmarSenha && email.isNotBlank() && senha.isNotBlank()) {
                            onSignUpComplete(email, senha)
                        } else {
                            println("Erro no cadastro: Verifique os campos.")
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = senha == confirmarSenha && email.isNotBlank() && senha.isNotBlank(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Azulbebe
                    )
                ) {
                    Text("CONCLUIR CADASTRO")
                }
            }
        }
    }
}

@Preview(showBackground = true, device = "spec:shape=Normal,width=360,height=640,unit=dp")
@Composable
fun TelaCadastroScreenPreview() {
    AppNewQuizTheme {
        TelaCadastroScreen(
            onNavigateBack = { println("Navegar de volta") },
            onSignUpComplete = { email, senha ->
                println("Cadastro concluído com: $email")
            }
        )
    }
}

