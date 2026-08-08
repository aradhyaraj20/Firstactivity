package com.example.firstactivity.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.firstactivity.R
import com.example.firstactivity.activities.RecipeDetailActivity
import com.example.firstactivity.adapters.RecipeAdapter
import com.example.firstactivity.databinding.FragmentFavoritesBinding
import com.example.firstactivity.viewmodels.RecipeViewModel

class FavoritesFragment : Fragment() {
    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!

    private val viewModel: RecipeViewModel by viewModels()
    private lateinit var adapter: RecipeAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        adapter = RecipeAdapter(
            onRecipeClick = { recipe ->
                val intent = Intent(requireContext(), RecipeDetailActivity::class.java)
                intent.putExtra("RECIPE_ID", recipe.id)
                startActivity(intent)
            },
            onFavoriteClick = { recipe ->
                viewModel.toggleFavorite(recipe)
            }
        )
        binding.rvFavorites.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.favoriteRecipes.observe(viewLifecycleOwner) { recipes ->
            if (recipes.isEmpty()) {
                binding.layoutEmpty.emptyStateRoot.visibility = View.VISIBLE
                binding.layoutEmpty.tvEmptyMessage.text = getString(R.string.no_favorites)
            } else {
                binding.layoutEmpty.emptyStateRoot.visibility = View.GONE
            }
            adapter.submitList(recipes)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
