package com.channapatna.namma.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.channapatna.namma.R
import com.channapatna.namma.adapters.ToyAdapter
import com.channapatna.namma.databinding.FragmentCatalogBinding
import com.channapatna.namma.utils.FirebaseRepository
import com.google.android.material.chip.Chip
import kotlinx.coroutines.launch

class CatalogFragment : Fragment() {

    private var _binding: FragmentCatalogBinding? = null
    private val binding get() = _binding!!
    private var selectedCategory: String? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCatalogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvToys.layoutManager = GridLayoutManager(requireContext(), 2)

        setupCategoryChips()
        loadToys(null)
    }

    private fun setupCategoryChips() {
        val categories = listOf(
            getString(R.string.category_all)      to null,
            getString(R.string.category_animals)  to "animals",
            getString(R.string.category_vehicles) to "vehicles",
            getString(R.string.category_puzzles)  to "puzzles",
            getString(R.string.category_dolls)    to "dolls"
        )

        categories.forEach { (label, value) ->
            val chip = Chip(requireContext()).apply {
                text = label
                isCheckable = true
                isChecked = value == null
                setOnClickListener { loadToys(value) }
            }
            binding.chipGroupCategories.addView(chip)
        }
    }

    private fun loadToys(category: String?) {
        selectedCategory = category
        lifecycleScope.launch {
            binding.progressBar.visibility = View.VISIBLE
            val toys = FirebaseRepository.getToys(category)
            binding.progressBar.visibility = View.GONE
            binding.rvToys.adapter = ToyAdapter(toys)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
