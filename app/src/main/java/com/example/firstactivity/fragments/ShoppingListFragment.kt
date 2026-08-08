package com.example.firstactivity.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.firstactivity.R
import com.example.firstactivity.adapters.ShoppingListAdapter
import com.example.firstactivity.databinding.FragmentShoppingListBinding
import com.example.firstactivity.models.ShoppingItem
import com.example.firstactivity.viewmodels.RecipeViewModel

class ShoppingListFragment : Fragment() {
    private var _binding: FragmentShoppingListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: RecipeViewModel by viewModels()
    private lateinit var adapter: ShoppingListAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentShoppingListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeViewModel()
        
        binding.btnClearChecked.setOnClickListener {
            viewModel.clearCheckedItems()
        }
    }

    private fun setupRecyclerView() {
        adapter = ShoppingListAdapter { item ->
            viewModel.updateShoppingItem(item)
        }
        binding.rvShoppingList.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.shoppingItems.observe(viewLifecycleOwner) { items ->
            if (items.isEmpty()) {
                binding.layoutEmpty.emptyStateRoot.visibility = View.VISIBLE
                binding.layoutEmpty.tvEmptyMessage.text = getString(R.string.no_shopping_items)
            } else {
                binding.layoutEmpty.emptyStateRoot.visibility = View.GONE
            }
            adapter.submitList(items)
        }
    }

    private fun addDummyItems() {
        val dummyItems = listOf(
            ShoppingItem(userId = 1, name = "Garlic cloves", quantity = "3", source = "manual"),
            ShoppingItem(userId = 1, name = "Heavy cream", quantity = "1 cup", source = "manual"),
            ShoppingItem(userId = 1, name = "Pasta", quantity = "200g", source = "manual")
        )
        dummyItems.forEach { viewModel.addShoppingItem(it) }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
