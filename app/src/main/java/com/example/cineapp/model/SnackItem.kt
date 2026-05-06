package com.example.cineapp.model

/**
 * Data class que representa um item de snack/guloseima disponível no cinema.
 */
data class SnackItem(
    val id: Int,
    val nome: String,
    val descricao: String,
    val preco: Double,
    val emoji: String,
    var quantidade: Int = 0
)
