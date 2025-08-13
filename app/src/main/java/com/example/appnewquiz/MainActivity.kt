// app/src/main/java/com/example/appnewquiz/MainActivity.kt
package com.example.appnewquiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.appnewquiz.navigation.AppNavHost
import com.example.appnewquiz.ui.theme.AppNewQuizTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNewQuizTheme {
                // Usamos Surface para garantir que o tema seja aplicado corretamente
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavHost() // Isso inicia nosso sistema de navegação
                }
            }
        }
    }
}