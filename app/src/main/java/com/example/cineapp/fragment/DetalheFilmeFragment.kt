package com.example.cineapp.fragment

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.example.cineapp.R
import com.example.cineapp.databinding.FragmentDetalheFilmeBinding
import com.example.cineapp.model.Filme

/**
 * Fragment que exibe o detalhe de um filme selecionado.
 */
class DetalheFilmeFragment : Fragment() {

    companion object {
        private const val TAG = "DetalheFilmeFragment"
        private const val ARG_TITULO = "titulo"
        private const val ARG_CLASSIFICACAO = "classificacao"
        private const val ARG_GENERO = "genero"
        private const val ARG_DURACAO = "duracao"
        private const val ARG_SINOPSE = "sinopse"
        private const val ARG_IMAGEM_URL = "imagemUrl"
        private const val ARG_NOTA = "nota"

        /**
         * Factory method para criar uma instância com os dados do filme.
         * Padrão recomendado no Android para passar argumentos para Fragments.
         */
        fun newInstance(filme: Filme): DetalheFilmeFragment {
            return DetalheFilmeFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_TITULO, filme.titulo)
                    putString(ARG_CLASSIFICACAO, filme.classificacao)
                    putString(ARG_GENERO, filme.genero)
                    putString(ARG_DURACAO, filme.duracao)
                    putString(ARG_SINOPSE, filme.sinopse)
                    putString(ARG_IMAGEM_URL, filme.imagemUrl)
                    putFloat(ARG_NOTA, filme.nota)
                }
            }
        }
    }

    private var _binding: FragmentDetalheFilmeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        Log.d(TAG, "🎬 onCreateView: Inflando detalhe do filme.")
        _binding = FragmentDetalheFilmeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d(TAG, "🎬 onViewCreated: Populando dados do filme.")

        arguments?.let { args ->
            val titulo = args.getString(ARG_TITULO) ?: ""
            val classificacao = args.getString(ARG_CLASSIFICACAO) ?: ""
            val genero = args.getString(ARG_GENERO) ?: ""
            val duracao = args.getString(ARG_DURACAO) ?: ""
            val sinopse = args.getString(ARG_SINOPSE) ?: ""
            val imagemUrl = args.getString(ARG_IMAGEM_URL) ?: ""
            val nota = args.getFloat(ARG_NOTA, 0f)

            binding.apply {
                tvDetalheTitulo.text = titulo
                tvDetalheClassificacao.text = "Classificação: $classificacao anos"
                tvDetalheGenero.text = "Gênero: $genero"
                tvDetalheDuracao.text = "Duração: $duracao"
                tvDetalheSinopse.text = sinopse
                tvDetalheNota.text = "⭐ ${"%.1f".format(nota)} / 10"

                Glide.with(ivDetalhePoster.context)
                    .load(imagemUrl)
                    .placeholder(R.drawable.ic_movie_placeholder)
                    .error(R.drawable.ic_movie_placeholder)
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .centerCrop()
                    .into(ivDetalhePoster)

                btnVoltar.setOnClickListener {
                    parentFragmentManager.popBackStack()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
