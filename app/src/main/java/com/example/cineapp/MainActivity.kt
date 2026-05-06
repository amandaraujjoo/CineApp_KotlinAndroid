package com.example.cineapp

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.cineapp.databinding.ActivityMainBinding
import com.example.cineapp.fragment.FilmesFragment
import com.example.cineapp.fragment.PerfilFragment
import com.example.cineapp.fragment.PipocaFragment

/**
 * Activity principal do aplicativo CineApp.
 *
 * Uma Activity é o ponto de entrada de uma tela do aplicativo Android.
 * Ela hospeda os Fragments e gerencia a Bottom Navigation.
 *
 * Ciclo de vida da Activity (com Log para demonstração):
 * onCreate → onStart → onResume → (em uso) →
 * onPause → onStop → onDestroy
 */
class MainActivity : AppCompatActivity() {

    companion object {
        private const val TAG = "MainActivity"
    }

    private lateinit var binding: ActivityMainBinding

    // ========================
    // CICLO DE VIDA DA ACTIVITY
    // ========================

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "🎥 onCreate: Activity criada. Configurando UI.")

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        configurarBottomNavigation()

        // Carrega o Fragment inicial apenas na primeira criação
        if (savedInstanceState == null) {
            carregarFragment(FilmesFragment(), "filmes")
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "🎥 onStart: Activity visível para o usuário.")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "🎥 onResume: Activity em foreground e interativa.")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "🎥 onPause: Activity saindo do foreground.")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "🎥 onStop: Activity não está mais visível.")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "🎥 onDestroy: Activity sendo destruída.")
    }

    // ========================
    // CONFIGURAÇÃO DA NAVEGAÇÃO
    // ========================

    /**
     * Configura o Bottom Navigation View.
     *
     * O Bottom Navigation permite ao usuário navegar entre as principais
     * seções do app tocando em ícones na barra inferior da tela.
     */
    private fun configurarBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            Log.d(TAG, "🎥 Navegando para: ${item.title}")
            when (item.itemId) {
                R.id.nav_filmes -> {
                    carregarFragment(FilmesFragment(), "filmes")
                    true
                }
                R.id.nav_pipoca -> {
                    carregarFragment(PipocaFragment(), "pipoca")
                    true
                }
                R.id.nav_perfil -> {
                    carregarFragment(PerfilFragment(), "perfil")
                    true
                }
                else -> false
            }
        }
    }

    /**
     * Substitui o Fragment atual no container principal.
     */
    private fun carregarFragment(fragment: androidx.fragment.app.Fragment, tag: String) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.nav_host_fragment, fragment, tag)
            .commit()
    }
}
