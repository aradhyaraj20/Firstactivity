package com.example.firstactivity.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import com.example.firstactivity.R
import com.example.firstactivity.adapters.RecipeAdapter
import com.example.firstactivity.databinding.ActivityMyRecipesBinding
import com.example.firstactivity.utils.UserSessionManager
import com.example.firstactivity.viewmodels.RecipeViewModel

class MyRecipesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMyRecipesBinding
    private val viewModel: RecipeViewModel by viewModels()
    private lateinit var sessionManager: UserSessionManager
    private lateinit var adapter: RecipeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        binding = ActivityMyRecipesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        sessionManager = UserSessionManager(this)

        ViewCompat.setOnApplyWindowInsetsListener(binding.toolbar) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.updatePadding(top = systemBars.top)
            insets
        }

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        adapter = RecipeAdapter(
            onRecipeClick = { recipe ->
                val intent = Intent(this, RecipeDetailActivity::class.java)
                intent.putExtra("RECIPE_ID", recipe.id)
                startActivity(intent)
            },
            onFavoriteClick = { recipe ->
                viewModel.toggleFavorite(recipe)
            }
        )
        binding.rvMyRecipes.adapter = adapter
    }

    private fun observeViewModel() {
        val userId = sessionManager.getUserId()
        viewModel.allRecipes.observe(this) { recipes ->
            val userRecipes = recipes.filter { it.userId == userId || it.isUserAdded }
            
            if (userRecipes.isEmpty()) {
                binding.layoutEmpty.emptyStateRoot.visibility = View.VISIBLE
                binding.layoutEmpty.tvEmptyMessage.text = getString(R.string.no_recipes)
            } else {
                binding.layoutEmpty.emptyStateRoot.visibility = View.GONE
            }
            adapter.submitList(userRecipes)
        }
    }
}
