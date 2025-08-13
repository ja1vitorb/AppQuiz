package com.example.appnewquiz.telas

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appnewquiz.R
import com.example.appnewquiz.ui.theme.AppNewQuizTheme
import com.example.appnewquiz.ui.theme.AzulClaro
import com.example.appnewquiz.ui.theme.AzulEscuro
import com.example.appnewquiz.ui.theme.Branco

@Composable
fun TelaHomeScreen(
    nomeUsuario: String = "Fulano",
    onIniciarQuizClicked: () -> Unit,
    onProgressoClicked: () -> Unit,
    onSairClicked: () -> Unit
) {
    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(AzulClaro, Branco)
    )

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = backgroundBrush)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Cabeçalho com texto em negrito
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 40.dp, bottom = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(35.dp))
                Text(
                    text = "BEM-VINDO, ${nomeUsuario.uppercase()}!",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontSize = 35.sp,
                        fontWeight = FontWeight.Bold, // Fonte mais grossa
                        color = AzulEscuro
                    ),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "O que deseja fazer hoje?",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Medium,
                        color = AzulEscuro.copy(alpha = 0.8f)
                    )
                )
            }

            // Botões com proporção equilibrada
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 40.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Botão Iniciar Quiz
                ImageButton(
                    imageRes = R.drawable.palyazul,
                    contentDescription = "Iniciar Quiz",
                    onClick = onIniciarQuizClicked,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp) // Altura equilibrada
                        .padding(vertical = 10.dp)
                )

                // Botão Progresso
                ImageButton(
                    imageRes = R.drawable.grafico,
                    contentDescription = "Ver Progresso",
                    onClick = onProgressoClicked,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .padding(vertical = 10.dp)
                )
                Spacer(modifier = Modifier.height(40.dp))

                // Botão Sair
                ImageButton(
                    imageRes = R.drawable.sair2,
                    contentDescription = "Sair do App",
                    onClick = onSairClicked,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .padding(vertical = 10.dp)
                )
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
fun ImageButton(
    imageRes: Int,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = contentDescription,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Fit,
            alpha = 0.95f
        )
    }
}

@Preview(showBackground = true, device = "spec:shape=Normal,width=360,height=640,unit=dp")
@Composable
fun TelaHomeScreenPreview() {
    AppNewQuizTheme {
        TelaHomeScreen(
            onIniciarQuizClicked = { println("Iniciar Quiz clicado") },
            onProgressoClicked = { println("Progresso clicado") },
            onSairClicked = { println("Sair clicado") }
        )
    }
}