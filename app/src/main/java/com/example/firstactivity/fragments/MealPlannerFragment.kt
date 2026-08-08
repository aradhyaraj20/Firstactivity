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
import com.example.firstactivity.databinding.FragmentMealPlannerBinding
import com.example.firstactivity.viewmodels.RecipeViewModel
import java.util.Calendar
import java.util.Locale

class MealPlannerFragment : Fragment() {
    private var _binding: FragmentMealPlannerBinding? = null
    private val binding get() = _binding!!

    private val viewModel: RecipeViewModel by viewModels()
    private lateinit var adapter: RecipeAdapter
    private var selectedDate: String = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMealPlannerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupCalendar()
        
        // Default to today
        val calendar = Calendar.getInstance()
        onDateSelected(calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH))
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
        binding.rvMeals.adapter = adapter
    }

    private fun setupCalendar() {
        binding.calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            onDateSelected(year, month, dayOfMonth)
        }
    }

    private fun onDateSelected(year: Int, month: Int, day: Int) {
        // Format date: YYYY-MM-DD
        selectedDate = String.format(Locale.getDefault(), "%d-%02d-%02d", year, month + 1, day)
        binding.tvSelectedDate.text = getString(R.string.meals_for_date, selectedDate)
        
        observeMeals()
    }

    private fun observeMeals() {
        viewModel.getMealPlanByDate(selectedDate).observe(viewLifecycleOwner) { entries ->
            val recipeIds = entries.map { it.recipeId }
            if (recipeIds.isEmpty()) {
                binding.layoutEmpty.emptyStateRoot.visibility = View.VISIBLE
                binding.layoutEmpty.tvEmptyMessage.text = getString(R.string.no_meals_planned)
                adapter.submitList(emptyList())
            } else {
                binding.layoutEmpty.emptyStateRoot.visibility = View.GONE
                viewModel.getRecipesByIds(recipeIds).observe(viewLifecycleOwner) { recipes ->
                    adapter.submitList(recipes)
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
