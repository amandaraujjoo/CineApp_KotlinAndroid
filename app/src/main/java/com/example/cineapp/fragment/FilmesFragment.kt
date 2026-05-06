package com.example.cineapp.fragment

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.cineapp.adapter.FilmeAdapter
import com.example.cineapp.data.FilmeRepository
import com.example.cineapp.databinding.FragmentFilmesBinding

/**
 * Fragment que exibe a lista de filmes em cartaz.
 *
 * Um Fragment é um componente reutilizável de UI que representa
 * uma parte da tela. Pode ser combinado com outros fragments em
 * uma Activity para criar layouts multi-painel.
 *
 * Ciclo de vida do Fragment (com Log para demonstração):
 * onAttach → onCreate → onCreateView → onViewCreated →
 * onStart → onResume → (em uso) →
 * onPause → onStop → onDestroyView → onDetach
 */
class FilmesFragment : Fragment() {

    companion object {
        private const val TAG = "FilmesFragment"
    }

    private var _binding: FragmentFilmesBinding? = null
    private val binding get() = _binding!!

    private lateinit var filmeAdapter: FilmeAdapter
    private lateinit var repository: FilmeRepository

    // ========================
    // CICLO DE VIDA DO FRAGMENT
    // ========================

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Chamado quando o Fragment é criado
        // Inicializa componentes que devem sobreviver à recriação da View
        Log.d(TAG, "🎬 onCreate: Fragment criado. Inicializando repositório.")
        repository = FilmeRepository(requireContext())
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Chamado para criar a hierarquia de Views do Fragment
        Log.d(TAG, "🎬 onCreateView: Inflando o layout do Fragment.")
        _binding = FragmentFilmesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // Chamado após a View ser criada. Aqui configuramos os componentes de UI.
        Log.d(TAG, "🎬 onViewCreated: View criada. Configurando RecyclerView.")
        configurarRecyclerView()
        carregarFilmes()
    }

    override fun onStart() {
        super.onStart()
        // Fragment ficou visível para o usuário
        Log.d(TAG, "🎬 onStart: Fragment visível para o usuário.")
    }

    override fun onResume() {
        super.onResume()
        // Fragment está ativo e interagindo com o usuário
        Log.d(TAG, "🎬 onResume: Fragment ativo e em foreground.")
    }

    override fun onPause() {
        super.onPause()
        // Fragment não está mais em foreground
        Log.d(TAG, "🎬 onPause: Fragment saindo do foreground.")
    }

    override fun onStop() {
        super.onStop()
        // Fragment não está mais visível
        Log.d(TAG, "🎬 onStop: Fragment não está mais visível.")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        // Limpamos o binding para evitar memory leak
        Log.d(TAG, "🎬 onDestroyView: View destruída. Limpando binding.")
        _binding = null
    }

    // ========================
    // LÓGICA DA TELA
    // ========================

    private fun configurarRecyclerView() {
        filmeAdapter = FilmeAdapter { filme ->
            // Navega para o detalhe do filme ao clicar
            val fragment = DetalheFilmeFragment.newInstance(filme)
            parentFragmentManager.beginTransaction()
                .replace(
                    requireActivity().findViewById<ViewGroup>(
                        com.example.cineapp.R.id.nav_host_fragment
                    ).id,
                    fragment
                )
                .addToBackStack(null)
                .commit()
        }

        binding.recyclerViewFilmes.apply {
            adapter = filmeAdapter
            layoutManager = LinearLayoutManager(requireContext())
            setHasFixedSize(true)
        }
    }

    private fun carregarFilmes() {
        val filmes = repository.getFilmesEmCartaz()
        filmeAdapter.submitList(filmes)
        Log.d(TAG, "🎬 Carregados ${filmes.size} filmes em cartaz.")
    }
}
