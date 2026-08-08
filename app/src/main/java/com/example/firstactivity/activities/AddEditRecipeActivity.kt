package com.example.firstactivity.activities

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.lifecycle.lifecycleScope
import com.example.firstactivity.databinding.ActivityAddEditRecipeBinding
import com.example.firstactivity.models.Ingredient
import com.example.firstactivity.models.Recipe
import com.example.firstactivity.models.Step
import com.example.firstactivity.utils.UserSessionManager
import com.example.firstactivity.viewmodels.RecipeViewModel
import kotlinx.coroutines.launch

class AddEditRecipeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditRecipeBinding
    private val viewModel: RecipeViewModel by viewModels()
    private lateinit var sessionManager: UserSessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        binding = ActivityAddEditRecipeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        sessionManager = UserSessionManager(this)

        ViewCompat.setOnApplyWindowInsetsListener(binding.btnBack) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.updatePadding(top = systemBars.top)
            insets
        }

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnSave.setOnClickListener {
            saveRecipe()
        }
    }

    private fun saveRecipe() {
        val title = binding.etTitle.text.toString()
        val category = binding.etCategory.text.toString()
        val cookTime = binding.etCookTime.text.toString().toIntOrNull() ?: 0
        val servings = binding.etServings.text.toString().toIntOrNull() ?: 0
        val userId = sessionManager.getUserId()

        if (title.isBlank() || category.isBlank()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            val recipe = Recipe(
                title = title,
                category = category,
                cuisine = "Home Cooked",
                cookTimeMins = cookTime,
                servings = servings,
                isUserAdded = true,
                userId = userId
            )

            val recipeId = viewModel.insertRecipeSync(recipe)
            
            val sampleIngredients = listOf(
                Ingredient(recipeId = recipeId.toInt(), name = "Main Ingredient", quantity = "1 unit", category = "Pantry"),
                Ingredient(recipeId = recipeId.toInt(), name = "Seasoning", quantity = "to taste", category = "Spices")
            )
            
            sampleIngredients.forEach { viewModel.insertIngredient(it) }
            
            Toast.makeText(this@AddEditRecipeActivity, "Recipe saved!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
