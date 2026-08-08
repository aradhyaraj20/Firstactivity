package com.example.firstactivity.activities

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import coil.load
import com.example.firstactivity.R
import com.example.firstactivity.databinding.ActivityRecipeDetailBinding
import com.example.firstactivity.utils.UserSessionManager
import com.example.firstactivity.viewmodels.RecipeViewModel
import java.util.Calendar
import java.util.Locale

class RecipeDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRecipeDetailBinding
    private val viewModel: RecipeViewModel by viewModels()
    private lateinit var sessionManager: UserSessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        binding = ActivityRecipeDetailBinding.inflate(layoutInflater)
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

        val recipeId = intent.getIntExtra("RECIPE_ID", -1)
        if (recipeId != -1) {
            viewModel.getRecipeById(recipeId).observe(this) { recipe ->
                recipe?.let { r ->
                    binding.tvTitle.text = r.title
                    binding.tvDetails.text = getString(R.string.recipe_detail_format, r.cuisine, r.cookTimeMins, r.servings)
                    binding.ivHero.load(r.imageUri) {
                        crossfade(true)
                        placeholder(android.R.drawable.ic_menu_gallery)
                        error(android.R.drawable.ic_menu_gallery)
                    }
                    
                    binding.btnAddToPlan.setOnClickListener {
                        showDatePicker(r.id)
                    }
                }
            }
        }
    }

    private fun showDatePicker(recipeId: Int) {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(this, { _, selectedYear, selectedMonth, selectedDay ->
            val dateString = String.format(Locale.getDefault(), "%d-%02d-%02d", selectedYear, selectedMonth + 1, selectedDay)
            val userId = sessionManager.getUserId()
            
            viewModel.addMealToPlan(recipeId, dateString, "Lunch", userId)
            Toast.makeText(this, "Added to $dateString", Toast.LENGTH_SHORT).show()
        }, year, month, day)

        datePickerDialog.show()
    }
}
