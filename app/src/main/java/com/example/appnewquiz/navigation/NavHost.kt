// app/src/main/java/com/example/appnewquiz/navigation/NavHost.kt
package com.example.appnewquiz.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.appnewquiz.telas.TelaCadastroScreen
import com.example.appnewquiz.telas.TelaEstatisticas
import com.example.appnewquiz.telas.TelaHomeScreen
import com.example.appnewquiz.telas.TelaLoginScreen
import com.example.appnewquiz.telas.TelaPerguntaQuiz

// NavHost.kt
@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Rotas.Login.rota
    ) {
        composable(Rotas.Login.rota) {
            TelaLoginScreen(
                onLoginSuccess = {
                    navController.navigate(Rotas.Home.rota) {
                        popUpTo(Rotas.Login.rota) { inclusive = true }
                    }
                },
                onSignUpClicked = {
                    navController.navigate(Rotas.Cadastro.rota)
                }
            )
        }

        composable(Rotas.Cadastro.rota) {
            TelaCadastroScreen (
                onNavigateBack = { navController.popBackStack() },
                onSignUpComplete = { email, senha ->
                    // Aqui você pode adicionar lógica para salvar no banco de dados
                    // Depois navega para a tela home
                    navController.navigate(Rotas.Home.rota) {
                        popUpTo(Rotas.Login.rota) { inclusive = true }
                    }
                }
            )
        }

        composable(Rotas.Home.rota) {
            TelaHomeScreen(
                onIniciarQuizClicked = { navController.navigate(Rotas.Quiz.rota) },
                onProgressoClicked = { navController.navigate(Rotas.Estatisticas.rota) },
                onSairClicked = {
                    navController.navigate(Rotas.Login.rota) {
                        popUpTo(Rotas.Home.rota) { inclusive = true }
                    }
                }
            )
        }

        composable(Rotas.Quiz.rota) {
            TelaPerguntaQuiz(
                onVoltarClicked = { navController.popBackStack() },
                onProximaPergunta = { /* Lógica para próxima pergunta */ },
                onPerguntaAnterior = { /* Lógica para pergunta anterior */ },
                onRespostaSelecionada = { /* Lógica para resposta selecionada */ }
            )
        }

        composable(Rotas.Estatisticas.rota) {
            TelaEstatisticas(
                onVoltarClicked = { navController.popBackStack() }
            )
        }
    }
}