package com.example.appnewquiz.telas

import androidx.compose.foundation.background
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
fun TelaEstatisticas(
    historicoTentativas: List<Pair<Int, Int>> = listOf(
        Pair(1, 8),  // Tentativa 1: 8 acertos
        Pair(2, 5),  // Tentativa 2: 5 acertos
        Pair(3, 7),  // Tentativa 3: 7 acertos
        Pair(4, 9),  // Tentativa 4: 9 acertos
        Pair(5, 6)   // Tentativa 5: 6 acertos
    ),
    onVoltarClicked: () -> Unit
) {
    val maxAcertos = historicoTentativas.maxOfOrNull { it.second } ?: 10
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

                Text(
                    text = "Seu Progresso",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = AzulEscuro
                    ),
                    modifier = Modifier.align(Alignment.Center),
                    textAlign = TextAlign.Center
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(brush = backgroundBrush)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // Gráfico de barras
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.Bottom
            ) {
                historicoTentativas.forEach { (tentativa, acertos) ->
                    ColunaGrafico(
                        tentativa = tentativa,
                        acertos = acertos,
                        maxAcertos = maxAcertos,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Legenda
            Text(
                text = "Histórico de Tentativas",
                style = MaterialTheme.typography.titleMedium.copy(
                    color = AzulEscuro,
                    fontWeight = FontWeight.Bold
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Detalhes das tentativas
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = Branco,
                        shape = MaterialTheme.shapes.medium
                    )
                    .padding(16.dp)
            ) {
                historicoTentativas.forEach { (tentativa, acertos) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Tentativa $tentativa:",
                            style = MaterialTheme.typography.bodyLarge.copy(
                                color = AzulEscuro
                            )
                        )
                        Text(
                            text = "$acertos acertos",
                            style = MaterialTheme.typography.bodyLarge.copy(
                                color = AzulEscuro,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Resumo estatístico
            val mediaAcertos = historicoTentativas.map { it.second }.average()
            Text(
                text = "Média de acertos: ${"%.1f".format(mediaAcertos)}",
                style = MaterialTheme.typography.titleMedium.copy(
                    color = AzulEscuro,
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
    }
}

@Composable
fun ColunaGrafico(
    tentativa: Int,
    acertos: Int,
    maxAcertos: Int,
    modifier: Modifier = Modifier
) {
    val alturaFracionada = if (maxAcertos > 0) acertos.toFloat() / maxAcertos else 0f

    Column(
        modifier = modifier
            .padding(horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom
    ) {
        // Barra do gráfico
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height((alturaFracionada * 250).dp)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(verde, AzulEscuro)
                    ),
                    shape = MaterialTheme.shapes.small
                )
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Número de acertos
        Text(
            text = "$acertos",
            style = MaterialTheme.typography.bodySmall.copy(
                color = AzulEscuro,
                fontWeight = FontWeight.Bold
            )
        )

        Spacer(modifier = Modifier.height(4.dp))

        // Número da tentativa
        Text(
            text = "#$tentativa",
            style = MaterialTheme.typography.bodySmall.copy(
                color = AzulEscuro
            )
        )
    }
}

@Preview(showBackground = true, device = "spec:shape=Normal,width=360,height=640,unit=dp")
@Composable
fun TelaEstatisticasPreview() {
    AppNewQuizTheme {
        TelaEstatisticas(
            onVoltarClicked = { println("Voltar clicado") }
        )
    }
}