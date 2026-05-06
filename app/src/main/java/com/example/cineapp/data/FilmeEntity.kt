package com.example.cineapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidade Room que representa a tabela "filmes" no banco de dados SQLite local.
 *
 * @Entity mapeia esta classe para uma tabela no banco de dados.
 * @PrimaryKey define a chave primária da tabela.
 *
 * Uma entidade no contexto Android (Room) é uma classe que representa
 * uma tabela no banco de dados. Cada instância da classe é uma linha da tabela.
 */
@Entity(tableName = "filmes")
data class FilmeEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val titulo: String,
    val classificacao: String,
    val genero: String,
    val duracao: String,
    val sinopse: String,
    val imagemUrl: String,
    val nota: Float,
    val emCartaz: Boolean = true
)
