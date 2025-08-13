package com.example.appnewquiz.telas

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appnewquiz.ui.theme.AppNewQuizTheme
import com.example.appnewquiz.ui.theme.AzulClaro
import com.example.appnewquiz.ui.theme.AzulEscuro
import com.example.appnewquiz.ui.theme.Branco
import com.example.appnewquiz.ui.theme.verde

@Composable
fun TelaPerguntaQuiz(
    numeroPergunta: Int = 1,
    totalPerguntas: Int = 10,
    pergunta: String = "Qual é a capital do Brasil?",
    alternativas: List<String> = listOf(
        "Rio de Janeiro",
        "Brasília",
        "São Paulo",
        "Salvador"
    ),
    onVoltarClicked: () -> Unit,
    onProximaPergunta: () -> Unit,
    onPerguntaAnterior: () -> Unit,
    onRespostaSelecionada: (Int) -> Unit
) {
    var respostaSelecionada by remember { mutableStateOf<Int?>(null) }
    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(AzulClaro, Branco)
    )

    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                IconButton(
                    onClick = onVoltarClicked,
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Voltar",
                        tint = AzulEscuro,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(brush = backgroundBrush)
        ) {
            // Cabeçalho com número da pergunta
            Text(
                text = "Pergunta $numeroPergunta de $totalPerguntas",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = AzulEscuro
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                textAlign = TextAlign.Center
            )

            // Card da pergunta
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp)
                    .background(
                        color = Branco,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .border(
                        BorderStroke(2.dp, AzulEscuro),
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(24.dp)
            ) {
                Text(
                    text = pergunta,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize = 20.sp,
                        color = AzulEscuro
                    ),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Alternativas
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp)
            ) {
                alternativas.forEachIndexed { index, alternativa ->
                    AlternativaQuiz(
                        texto = alternativa,
                        selecionada = respostaSelecionada == index,
                        onSelecionar = {
                            respostaSelecionada = index
                            onRespostaSelecionada(index)
                        },
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Navegação entre perguntas
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = onPerguntaAnterior,
                    enabled = numeroPergunta > 1,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AzulEscuro,
                        disabledContainerColor = Color.Gray.copy(alpha = 0.5f)
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp)
                ) {
                    Text("Anterior")
                }

                Button(
                    onClick = onProximaPergunta,
                    enabled = numeroPergunta < totalPerguntas,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AzulEscuro,
                        disabledContainerColor = Color.Gray.copy(alpha = 0.5f)
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 8.dp)
                ) {
                    Text("Próxima")
                }
            }
        }
    }
}

@Composable
fun AlternativaQuiz(
    texto: String,
    selecionada: Boolean,
    onSelecionar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onSelecionar() }
            .background(
                color = if (selecionada) verde.copy(alpha = 0.2f) else Branco,
                shape = RoundedCornerShape(12.dp)
            )
            .border(
                BorderStroke(
                    width = 2.dp,
                    color = if (selecionada) verde else AzulEscuro.copy(alpha = 0.5f)
                ),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selecionada,
            onClick = null, // O clique é tratado pela Row
            colors = androidx.compose.material3.RadioButtonDefaults.colors(
                selectedColor = verde,
                unselectedColor = AzulEscuro
            )
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = texto,
            style = MaterialTheme.typography.bodyLarge.copy(
                color = if (selecionada) AzulEscuro else AzulEscuro.copy(alpha = 0.8f),
                fontWeight = if (selecionada) FontWeight.Bold else FontWeight.Normal
            ),
            modifier = Modifier.weight(1f)
        )
    }
}

@Preview(showBackground = true, device = "spec:shape=Normal,width=360,height=640,unit=dp")
@Composable
fun TelaPerguntaQuizPreview() {
    AppNewQuizTheme {
        TelaPerguntaQuiz(
            onVoltarClicked = { println("Voltar clicado") },
            onProximaPergunta = { println("Próxima pergunta") },
            onPerguntaAnterior = { println("Pergunta anterior") },
            onRespostaSelecionada = { println("Resposta selecionada: $it") }
        )
    }
}

