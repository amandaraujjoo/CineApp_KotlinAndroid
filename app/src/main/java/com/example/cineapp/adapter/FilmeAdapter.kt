package com.example.cineapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.example.cineapp.R
import com.example.cineapp.databinding.ItemFilmeBinding
import com.example.cineapp.model.Filme

/**
 * Adapter para a RecyclerView de filmes.
 *
 * O RecyclerView funciona com três partes principais:
 * 1. RecyclerView (layout): define a área de rolagem
 * 2. Adapter (este arquivo): conecta os dados à lista e cria/recicla as Views
 * 3. ViewHolder: representa cada item da lista individualmente
 *
 * Usamos ListAdapter com DiffUtil para atualizações eficientes da lista.
 */
class FilmeAdapter(
    private val onFilmeClick: (Filme) -> Unit
) : ListAdapter<Filme, FilmeAdapter.FilmeViewHolder>(FilmeDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FilmeViewHolder {
        val binding = ItemFilmeBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FilmeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FilmeViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    /**
     * ViewHolder representa um item individual da lista.
     * Mantém referência às Views para evitar chamadas custosas a findViewById.
     */
    inner class FilmeViewHolder(
        private val binding: ItemFilmeBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(filme: Filme) {
            binding.apply {
                tvTitulo.text = filme.titulo
                tvGenero.text = filme.genero
                tvDuracao.text = filme.duracao
                tvNota.text = String.format("%.1f", filme.nota)

                // Define a classificação indicativa com cor correspondente
                tvClassificacao.text = filme.classificacao
                val (bgColor, textColor) = getClassificacaoColors(filme.classificacao)
                tvClassificacao.setBackgroundColor(bgColor)
                tvClassificacao.setTextColor(textColor)

                // Carrega a imagem do poster usando Glide
                Glide.with(ivPoster.context)
                    .load(filme.imagemUrl)
                    .placeholder(R.drawable.ic_movie_placeholder)
                    .error(R.drawable.ic_movie_placeholder)
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .centerCrop()
                    .into(ivPoster)

                root.setOnClickListener { onFilmeClick(filme) }
            }
        }

        /**
         * Retorna as cores (background, texto) para a classificação indicativa
         * seguindo o padrão do Ministério da Justiça do Brasil.
         */
        private fun getClassificacaoColors(classificacao: String): Pair<Int, Int> {
            val context = binding.root.context
            return when (classificacao) {
                "Livre" -> Pair(
                    context.getColor(android.R.color.holo_green_dark),
                    context.getColor(android.R.color.white)
                )
                "10" -> Pair(
                    context.getColor(android.R.color.holo_blue_dark),
                    context.getColor(android.R.color.white)
                )
                "12" -> Pair(
                    context.getColor(android.R.color.holo_orange_dark),
                    context.getColor(android.R.color.white)
                )
                "14" -> Pair(
                    context.getColor(android.R.color.holo_orange_dark),
                    context.getColor(android.R.color.white)
                )
                "16" -> Pair(
                    context.getColor(android.R.color.holo_red_light),
                    context.getColor(android.R.color.white)
                )
                "18" -> Pair(
                    context.getColor(android.R.color.black),
                    context.getColor(android.R.color.white)
                )
                else -> Pair(
                    context.getColor(android.R.color.darker_gray),
                    context.getColor(android.R.color.white)
                )
            }
        }
    }

    /**
     * DiffCallback permite que o RecyclerView saiba quais itens mudaram,
     * evitando redesenhar a lista inteira desnecessariamente.
     */
    class FilmeDiffCallback : DiffUtil.ItemCallback<Filme>() {
        override fun areItemsTheSame(oldItem: Filme, newItem: Filme): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Filme, newItem: Filme): Boolean {
            return oldItem == newItem
        }
    }
}
