package com.example.cineapp.fragment

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.cineapp.databinding.FragmentPerfilBinding

/**
 * Fragment que exibe o perfil do usuário.
 *
 * Demonstra o ciclo de vida do Fragment com logs em cada método.
 */
class PerfilFragment : Fragment() {

    companion object {
        private const val TAG = "PerfilFragment"
    }

    private var _binding: FragmentPerfilBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "👤 onCreate: PerfilFragment criado.")
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        Log.d(TAG, "👤 onCreateView: Inflando layout do Perfil.")
        _binding = FragmentPerfilBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d(TAG, "👤 onViewCreated: Configurando tela de Perfil.")
        configurarPerfil()
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "👤 onStart: PerfilFragment visível.")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "👤 onResume: PerfilFragment ativo.")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "👤 onPause: PerfilFragment pausado.")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "👤 onStop: PerfilFragment parado.")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d(TAG, "👤 onDestroyView: View do Perfil destruída.")
        _binding = null
    }

    private fun configurarPerfil() {
        binding.apply {
            // Dados mockados do usuário
            tvNomeUsuario.text = "Amanda Silva"
            tvEmailUsuario.text = "amanda@email.com"
            tvFilmesAssistidos.text = "12"
            tvFilmesNaLista.text = "5"
            tvCidadeUsuario.text = "Brasília, DF"

            btnEditarPerfil.setOnClickListener {
                Toast.makeText(
                    requireContext(),
                    "Funcionalidade de edição em breve!",
                    Toast.LENGTH_SHORT
                ).show()
            }

            btnMinhaLista.setOnClickListener {
                Toast.makeText(
                    requireContext(),
                    "Minha lista de filmes em breve!",
                    Toast.LENGTH_SHORT
                ).show()
            }

            btnHistorico.setOnClickListener {
                Toast.makeText(
                    requireContext(),
                    "Histórico de filmes em breve!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}
