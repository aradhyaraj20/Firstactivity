package com.example.firstactivity.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.firstactivity.R
import com.example.firstactivity.activities.AddEditRecipeActivity
import com.example.firstactivity.activities.RecipeDetailActivity
import com.example.firstactivity.adapters.RecipeAdapter
import com.example.firstactivity.databinding.FragmentHomeBinding
import com.example.firstactivity.models.Recipe
import com.example.firstactivity.viewmodels.RecipeViewModel
import com.google.android.material.chip.Chip

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: RecipeViewModel by viewModels()
    private lateinit var adapter: RecipeAdapter
    private var currentCategory: String = "All"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupChips()
        observeViewModel()

        binding.fabAddRecipe.setOnClickListener {
            startActivity(Intent(requireContext(), AddEditRecipeActivity::class.java))
        }

        binding.layoutEmpty.btnLoadSample.setOnClickListener {
            addSeedData()
        }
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
        binding.rvRecipes.adapter = adapter
    }

    private fun setupChips() {
        binding.chipGroup.setOnCheckedStateChangeListener { group, checkedIds ->
            if (checkedIds.isNotEmpty()) {
                val chip = group.findViewById<Chip>(checkedIds[0])
                currentCategory = chip.text.toString()
                observeViewModel()
            }
        }
    }

    private fun observeViewModel() {
        viewModel.allRecipes.observe(viewLifecycleOwner) { recipes ->
            val filteredRecipes = if (currentCategory == "All") {
                recipes
            } else {
                recipes.filter { it.category == currentCategory }
            }

            if (filteredRecipes.isEmpty()) {
                binding.layoutEmpty.emptyStateRoot.visibility = View.VISIBLE
                binding.layoutEmpty.tvEmptyMessage.text = getString(R.string.no_recipes)
                binding.layoutEmpty.btnLoadSample.visibility = if (recipes.isEmpty()) View.VISIBLE else View.GONE
            } else {
                binding.layoutEmpty.emptyStateRoot.visibility = View.GONE
            }
            adapter.submitList(filteredRecipes)
        }
    }

    private fun addSeedData() {
        val seedRecipes = listOf(
            Recipe(title = "Creamy Garlic Pasta", category = "Lunch", cuisine = "Italian", cookTimeMins = 25, servings = 2),
            Recipe(title = "Berry Smoothie", category = "Breakfast", cuisine = "American", cookTimeMins = 10, servings = 1),
            Recipe(title = "Chicken Curry", category = "Dinner", cuisine = "Indian", cookTimeMins = 45, servings = 4)
        )
        seedRecipes.forEach { viewModel.insertRecipe(it) }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
