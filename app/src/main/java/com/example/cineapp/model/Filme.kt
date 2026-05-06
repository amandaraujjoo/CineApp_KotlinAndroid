package com.example.cineapp.model

/**
 * Data class que representa um Filme em cartaz.
 *
 * Uma data class em Kotlin gera automaticamente:
 * - toString(), equals(), hashCode(), copy()
 * - É ideal para objetos que apenas carregam dados
 */
data class Filme(
    val id: Int,
    val titulo: String,
    val classificacao: String,       // Ex: "Livre", "10", "12", "14", "16", "18"
    val genero: String,
    val duracao: String,             // Ex: "2h 15min"
    val sinopse: String,
    val imagemUrl: String,           // URL da capa do filme
    val nota: Float,                 // Nota de 0 a 10
    val emCartaz: Boolean = true
)
