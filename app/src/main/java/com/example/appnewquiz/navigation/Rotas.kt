// Rotas.kt
sealed class Rotas(val rota: String) {
    object Login : Rotas("login")
    object Cadastro : Rotas("cadastro")
    object Home : Rotas("home")
    object Quiz : Rotas("quiz")
    object Estatisticas : Rotas("estatisticas")
}