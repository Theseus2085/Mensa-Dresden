package com.example.mensa.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.mensa.databinding.ItemMealBinding
import com.example.mensa.ui.model.MealUi

class MealsAdapter(
    private val meals: List<MealUi>
) : RecyclerView.Adapter<MealsAdapter.MealVH>() {

    inner class MealVH(private val binding: ItemMealBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(meal: MealUi) {
            binding.tvName.text = meal.name
            binding.tvCategory.text = meal.category
            binding.tvNotes.text = meal.notes
            binding.tvPrice.text = meal.price

            // Load image with Coil; fallback to placeholder if null or error
            meal.imageUrl?.let { url ->
                binding.ivImage.load(url) {
                    crossfade(true)
                    placeholder(R.drawable.ic_food_placeholder)
                    error(R.drawable.ic_food_placeholder)
                }
            } ?: run {
                binding.ivImage.setImageResource(R.drawable.ic_food_placeholder)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MealVH {
        val binding = ItemMealBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MealVH(binding)
    }

    override fun onBindViewHolder(holder: MealVH, position: Int) {
        holder.bind(meals[position])
    }

    override fun getItemCount(): Int = meals.size
}