package com.example.firstactivity.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.firstactivity.R
import com.example.firstactivity.activities.LoginActivity
import com.example.firstactivity.activities.MyRecipesActivity
import com.example.firstactivity.activities.SettingsActivity
import com.example.firstactivity.databinding.FragmentProfileBinding
import com.example.firstactivity.utils.UserSessionManager
import com.example.firstactivity.viewmodels.RecipeViewModel

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private lateinit var sessionManager: UserSessionManager
    private val viewModel: RecipeViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        sessionManager = UserSessionManager(requireContext())
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        binding.tvUserName.text = sessionManager.getUserName() ?: "User"
        binding.tvUserEmail.text = getString(R.string.active_member)

        // Dynamic Stats
        viewModel.favoriteRecipes.observe(viewLifecycleOwner) { recipes ->
            binding.tvSavedCount.text = recipes.size.toString()
        }

        // Static or Dynamic Planned count (simplified for now)
        binding.tvPlannedCount.text = 0.toString()

        binding.btnMyRecipes.setOnClickListener {
            startActivity(Intent(requireContext(), MyRecipesActivity::class.java))
        }

        binding.btnSettings.setOnClickListener {
            startActivity(Intent(requireContext(), SettingsActivity::class.java))
        }

        binding.btnLogout.setOnClickListener {
            sessionManager.clearSession()
            val intent = Intent(requireContext(), LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
