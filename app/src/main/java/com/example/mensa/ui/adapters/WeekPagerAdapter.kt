package com.example.mensa.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mensa.databinding.ItemDayBinding
import com.example.mensa.ui.model.DayUi

class WeekPagerAdapter(
    private val days: List<DayUi>
) : RecyclerView.Adapter<WeekPagerAdapter.DayVH>() {

    inner class DayVH(private val binding: ItemDayBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(day: DayUi) {
            binding.tvDate.text =
                java.text.SimpleDateFormat("EEE, dd MMM", java.util.Locale.getDefault())
                    .format(java.util.Date(day.date.toEpochDay()))
            binding.rvMeals.apply {
                layoutManager = androidx.recyclerview.widget.LinearLayoutManager(binding.root.context)
                adapter = MealsAdapter(day.meals)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DayVH {
        val binding = ItemDayBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return DayVH(binding)
    }

    override fun onGetItemPosition(item: RecyclerView.ViewHolder): Int {
        return RecyclerView.NO_POSITION   // force reload when data changes
    }

    override fun onBindViewHolder(holder: DayVH, position: Int) {
        holder.bind(days[position])
    }

    override fun getItemCount(): Int = days.size
}