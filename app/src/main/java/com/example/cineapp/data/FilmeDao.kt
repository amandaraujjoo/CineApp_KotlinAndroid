package com.example.cineapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

/**
 * DAO (Data Access Object) - interface que define as operações
 * de banco de dados para a entidade FilmeEntity.
 */
@Dao
interface FilmeDao {

    @Query("SELECT * FROM filmes WHERE emCartaz = 1")
    suspend fun getFilmesEmCartaz(): List<FilmeEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserirFilmes(filmes: List<FilmeEntity>)

    @Query("SELECT COUNT(*) FROM filmes")
    suspend fun contarFilmes(): Int
}
