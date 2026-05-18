package com.channapatna.namma.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.channapatna.namma.R
import com.channapatna.namma.databinding.FragmentVerifyBinding
import com.channapatna.namma.utils.FirebaseRepository
import kotlinx.coroutines.launch

class VerifyFragment : Fragment() {

    private var _binding: FragmentVerifyBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentVerifyBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnVerify.setOnClickListener {
            val toyId = binding.etToyId.text.toString().trim()
            when {
                toyId.isEmpty()   -> showError(getString(R.string.error_empty_id))
                toyId.length != 6 -> showError(getString(R.string.error_invalid_id_length))
                else              -> verifyToy(toyId)
            }
        }

        // Dismiss error on new input
        binding.etToyId.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                binding.tvError.visibility = View.GONE
                binding.cardArtisan.visibility = View.GONE
            }
            override fun afterTextChanged(s: android.text.Editable?) {}
        })
    }

    private fun verifyToy(toyId: String) {
        binding.btnVerify.isEnabled = false
        binding.progressBar.visibility = View.VISIBLE
        binding.cardArtisan.visibility = View.GONE
        binding.tvError.visibility = View.GONE

        lifecycleScope.launch {
            val result = FirebaseRepository.verifyToy(toyId)
            binding.progressBar.visibility = View.GONE
            binding.btnVerify.isEnabled = true

            if (result.isValid && result.artisan != null) {
                val artisan = result.artisan
                with(binding) {
                    tvArtisanName.text = artisan.name
                    tvArtisanNameKannada.text = artisan.nameKannada
                    tvVillage.text = artisan.village
                    tvExperience.text = getString(R.string.experience_label, artisan.experience)
                    tvToysMade.text = getString(R.string.toys_made_label, artisan.toysMade)
                    tvWoodType.text = artisan.woodType
                    tvToyName.text = artisan.toyName
                    tvToyId.text = getString(R.string.toy_id_label, toyId)
                    chipGi.visibility = if (artisan.isGiCertified) View.VISIBLE else View.GONE

                    if (artisan.profileImageUrl.isNotEmpty()) {
                        Glide.with(requireContext())
                            .load(artisan.profileImageUrl)
                            .placeholder(R.drawable.ic_artisan_placeholder)
                            .circleCrop()
                            .into(ivArtisan)
                    } else {
                        ivArtisan.setImageResource(R.drawable.ic_artisan_placeholder)
                    }

                    cardArtisan.visibility = View.VISIBLE
                    val slideUp = AnimationUtils.loadAnimation(requireContext(), R.anim.slide_up)
                    cardArtisan.startAnimation(slideUp)
                }
            } else {
                showError(result.errorMessage)
            }
        }
    }

    private fun showError(message: String) {
        binding.tvError.text = message
        binding.tvError.visibility = View.VISIBLE
        binding.cardArtisan.visibility = View.GONE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
