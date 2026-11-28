package com.example.login

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.login.databinding.FragmentStatementBinding
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class FragmentStatement : Fragment() {

    private var _binding: FragmentStatementBinding? = null
    private val binding get() = _binding!!

    private val adapter = StatementAdapter()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStatementBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.rvStatements.layoutManager = LinearLayoutManager(requireContext())
        binding.rvStatements.adapter = adapter
        loadStatements()
    }

    private fun loadStatements() {
        binding.progress.visibility = View.VISIBLE

        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val response = ApiClient.api.getStatements()
                adapter.submitList(response.statement)
            } catch (e: CancellationException) {
                throw e // la pantalla se cerró: no tocar la vista
            } catch (e: Exception) {
                showError()
            }
            binding.progress.visibility = View.GONE
        }
    }

    private fun showError() {
        AlertDialog.Builder(requireContext())
            .setTitle(R.string.alert_title)
            .setMessage(R.string.error_network)
            .setPositiveButton(R.string.ok, null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null // el fragment no debe guardar la vista cuando ya no existe
    }
}