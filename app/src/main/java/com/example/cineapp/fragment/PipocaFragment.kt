package com.example.cineapp.fragment

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.cineapp.databinding.FragmentPipocaBinding
import com.example.cineapp.model.SnackItem

/**
 * Fragment que exibe o cardápio de pipoca e guloseimas do cinema.
 */
class PipocaFragment : Fragment() {

    companion object {
        private const val TAG = "PipocaFragment"
    }

    private var _binding: FragmentPipocaBinding? = null
    private val binding get() = _binding!!

    private val snacks = mutableListOf(
        SnackItem(1, "Pipoca Salgada P", "Pipoca salgada com manteiga - Pequena", 12.00, "🍿"),
        SnackItem(2, "Pipoca Salgada M", "Pipoca salgada com manteiga - Média", 16.00, "🍿"),
        SnackItem(3, "Pipoca Salgada G", "Pipoca salgada com manteiga - Grande", 20.00, "🍿"),
        SnackItem(4, "Pipoca Doce M", "Pipoca caramelizada - Média", 18.00, "🍯"),
        SnackItem(5, "Refrigerante P", "Coca-Cola, Pepsi ou Guaraná - 300ml", 10.00, "🥤"),
        SnackItem(6, "Refrigerante G", "Coca-Cola, Pepsi ou Guaraná - 500ml", 14.00, "🥤"),
        SnackItem(7, "Água mineral", "Garrafa 500ml", 6.00, "💧"),
        SnackItem(8, "Nachos", "Nachos com molho de queijo", 22.00, "🧀"),
        SnackItem(9, "M&M's", "Pacote 45g", 9.00, "🍬"),
        SnackItem(10, "Bala de urso", "Pacote Haribo 80g", 11.00, "🐻"),
        SnackItem(11, "Combo Casal", "2 Pipocas G + 2 Refri G", 52.00, "💑"),
        SnackItem(12, "Combo Família", "4 Pipocas M + 4 Refri P + 2 M&M's", 90.00, "👨‍👩‍👧‍👦")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "🍿 onCreate: PipocaFragment criado.")
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        Log.d(TAG, "🍿 onCreateView: Inflando layout da Pipoca.")
        _binding = FragmentPipocaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d(TAG, "🍿 onViewCreated: Configurando cardápio.")
        construirCardapio()
        atualizarTotal()
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "🍿 onResume: PipocaFragment ativo.")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "🍿 onPause: PipocaFragment pausado.")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d(TAG, "🍿 onDestroyView: View da Pipoca destruída.")
        _binding = null
    }

    private fun construirCardapio() {
        val container = binding.containerSnacks
        container.removeAllViews()

        val inflater = LayoutInflater.from(requireContext())

        snacks.forEach { snack ->
            val itemView = inflater.inflate(
                com.example.cineapp.R.layout.item_snack,
                container,
                false
            )

            itemView.findViewById<android.widget.TextView>(
                com.example.cineapp.R.id.tvSnackEmoji
            ).text = snack.emoji

            itemView.findViewById<android.widget.TextView>(
                com.example.cineapp.R.id.tvSnackNome
            ).text = snack.nome

            itemView.findViewById<android.widget.TextView>(
                com.example.cineapp.R.id.tvSnackDescricao
            ).text = snack.descricao

            itemView.findViewById<android.widget.TextView>(
                com.example.cineapp.R.id.tvSnackPreco
            ).text = "R$ ${"%.2f".format(snack.preco)}"

            val tvQuantidade = itemView.findViewById<android.widget.TextView>(
                com.example.cineapp.R.id.tvSnackQuantidade
            )
            tvQuantidade.text = snack.quantidade.toString()

            itemView.findViewById<android.widget.Button>(
                com.example.cineapp.R.id.btnMenos
            ).setOnClickListener {
                if (snack.quantidade > 0) {
                    snack.quantidade--
                    tvQuantidade.text = snack.quantidade.toString()
                    atualizarTotal()
                }
            }

            itemView.findViewById<android.widget.Button>(
                com.example.cineapp.R.id.btnMais
            ).setOnClickListener {
                snack.quantidade++
                tvQuantidade.text = snack.quantidade.toString()
                atualizarTotal()
            }

            container.addView(itemView)
        }
    }

    private fun atualizarTotal() {
        val total = snacks.sumOf { it.preco * it.quantidade }
        val totalItens = snacks.sumOf { it.quantidade }
        binding.tvTotal.text = "Total: R$ ${"%.2f".format(total)}"
        binding.btnFinalizar.text = if (totalItens > 0) "Finalizar Pedido ($totalItens itens)" else "Nenhum item selecionado"
        binding.btnFinalizar.isEnabled = totalItens > 0

        binding.btnFinalizar.setOnClickListener {
            Toast.makeText(
                requireContext(),
                "Pedido enviado! Total: R$ ${"%.2f".format(total)} 🍿",
                Toast.LENGTH_LONG
            ).show()
            // Reseta os pedidos
            snacks.forEach { it.quantidade = 0 }
            construirCardapio()
            atualizarTotal()
        }
    }
}
