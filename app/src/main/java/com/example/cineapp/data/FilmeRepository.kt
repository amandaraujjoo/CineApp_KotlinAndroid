package com.example.cineapp.data

import android.content.Context
import com.example.cineapp.model.Filme

/**
 * Repositório responsável por fornecer os dados dos filmes.
 * Centraliza o acesso aos dados (banco local ou dados mockados).
 */
class FilmeRepository(context: Context) {

    private val filmeDao = AppDatabase.getDatabase(context).filmeDao()

    /**
     * Retorna a lista de filmes em cartaz nos cinemas brasileiros.
     * Em um app real, esses dados viriam de uma API como TMDb ou Ingresso.com
     */
    fun getFilmesEmCartaz(): List<Filme> {
        return listOf(
            Filme(
                id = 1,
                titulo = "Missão Impossível: O Acerto Final – Parte 2",
                classificacao = "12",
                genero = "Ação / Aventura",
                duracao = "2h 49min",
                sinopse = "Ethan Hunt enfrenta sua missão mais perigosa em uma corrida contra o tempo para impedir uma IA chamada 'A Entidade' de desencadear o caos global.",
                imagemUrl = "https://image.tmdb.org/t/p/w500/z53D72EAOxGRqdr7KXXWp9dJiDe.jpg",
                nota = 8.2f
            ),
            Filme(
                id = 2,
                titulo = "Lilo & Stitch",
                classificacao = "Livre",
                genero = "Animação / Família",
                duracao = "1h 48min",
                sinopse = "A jovem havaiana Lilo adota o que ela pensa ser um cachorro incomum, que na verdade é um alienígena geneticamente modificado chamado Stitch.",
                imagemUrl = "https://image.tmdb.org/t/p/w500/4YPbQwKrEfGpFnYBvTgJbsAGlMB.jpg",
                nota = 7.8f
            ),
            Filme(
                id = 3,
                titulo = "Ballerina",
                classificacao = "16",
                genero = "Ação / Thriller",
                duracao = "2h 15min",
                sinopse = "Uma jovem assassina busca vingança contra os homens que mataram sua família, com treinamento no mundo de John Wick.",
                imagemUrl = "https://image.tmdb.org/t/p/w500/lgOLUoUoV3TeNk4jHFAuqnAZ1oG.jpg",
                nota = 7.5f
            ),
            Filme(
                id = 4,
                titulo = "Karate Kid: Lendas",
                classificacao = "10",
                genero = "Ação / Drama",
                duracao = "1h 56min",
                sinopse = "Li Fong é forçado a se mudar para Nova York com sua mãe e descobre que o karatê pode lhe ajudar a se adaptar à nova vida.",
                imagemUrl = "https://image.tmdb.org/t/p/w500/nGxUxi3PoCOR4AbMkxbUTx7tMID.jpg",
                nota = 7.1f
            ),
            Filme(
                id = 5,
                titulo = "Thunderbolts*",
                classificacao = "12",
                genero = "Ação / Super-herói",
                duracao = "2h 6min",
                sinopse = "Um grupo de anti-heróis da Marvel é reunido para uma missão secreta, tendo que lidar com suas próprias falhas e traumas.",
                imagemUrl = "https://image.tmdb.org/t/p/w500/m9EtP01MaBEQcQNMHiWnmPbHFmE.jpg",
                nota = 7.4f
            ),
            Filme(
                id = 6,
                titulo = "A Minecraft Movie",
                classificacao = "Livre",
                genero = "Aventura / Fantasia",
                duracao = "1h 41min",
                sinopse = "Quatro aventureiros são sugados para o mundo pixelado de Minecraft e devem dominar o universo para sobreviver e voltar para casa.",
                imagemUrl = "https://image.tmdb.org/t/p/w500/lMaNFB8ByRLjxZbRYN7vxnE0mh1.jpg",
                nota = 6.5f
            ),
            Filme(
                id = 7,
                titulo = "Final Destination: Sangue no Horizonte",
                classificacao = "18",
                genero = "Terror / Suspense",
                duracao = "1h 50min",
                sinopse = "Uma jovem recebe uma visão do futuro e salva um grupo de pessoas de uma morte certa, mas a Morte passa a cobrar a dívida de cada um.",
                imagemUrl = "https://image.tmdb.org/t/p/w500/6WxhEvFsauuACfv8HyoVX6mZKFj.jpg",
                nota = 6.8f
            ),
            Filme(
                id = 8,
                titulo = "Como Eu Era Antes de Você – De Volta ao Começo",
                classificacao = "12",
                genero = "Romance / Drama",
                duracao = "2h 1min",
                sinopse = "Lou Clark encontra um novo amor e enfrenta escolhas que vão definir seu futuro, em uma jornada de autodescoberta e recomeço.",
                imagemUrl = "https://image.tmdb.org/t/p/w500/qHNGQgAQOOUNYP5n3MJ1HZ2tEF2.jpg",
                nota = 7.0f
            )
        )
    }

    /**
     * Converte Filme (model) para FilmeEntity (banco de dados)
     */
    fun Filme.toEntity(): FilmeEntity = FilmeEntity(
        id = this.id,
        titulo = this.titulo,
        classificacao = this.classificacao,
        genero = this.genero,
        duracao = this.duracao,
        sinopse = this.sinopse,
        imagemUrl = this.imagemUrl,
        nota = this.nota,
        emCartaz = this.emCartaz
    )

    /**
     * Converte FilmeEntity (banco de dados) para Filme (model)
     */
    fun FilmeEntity.toModel(): Filme = Filme(
        id = this.id,
        titulo = this.titulo,
        classificacao = this.classificacao,
        genero = this.genero,
        duracao = this.duracao,
        sinopse = this.sinopse,
        imagemUrl = this.imagemUrl,
        nota = this.nota,
        emCartaz = this.emCartaz
    )
}
