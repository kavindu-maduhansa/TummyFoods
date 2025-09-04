package com.example.tummyfoods.other.items

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.tummyfoods.R
import com.example.tummyfoods.other.details.Category

class CategoryAdapter(
    private var categories: List<Category>,
    private val onCategoryClick: (Category) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    private var selectedPosition = -1

    fun updateCategories(newCategories: List<Category>) {
        categories = newCategories
        notifyDataSetChanged()
    }

    fun setSelectedCategory(position: Int) {
        val previousPosition = selectedPosition
        selectedPosition = position
        notifyItemChanged(previousPosition)
        notifyItemChanged(selectedPosition)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category, parent, false)
        return CategoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.bind(categories[position], position == selectedPosition)
    }

    override fun getItemCount(): Int = categories.size

    inner class CategoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvCategoryName: TextView = itemView.findViewById(R.id.tvCategoryName)

        fun bind(category: Category, isSelected: Boolean) {
            tvCategoryName.text = category.name
            
            // Update appearance based on selection
            if (isSelected) {
                tvCategoryName.setBackgroundResource(R.drawable.category_selected_bg)
                tvCategoryName.setTextColor(itemView.context.getColor(R.color.white))
            } else {
                tvCategoryName.setBackgroundResource(R.drawable.category_unselected_bg)
                tvCategoryName.setTextColor(itemView.context.getColor(R.color.textPrimary))
            }

            itemView.setOnClickListener {
                onCategoryClick(category)
                setSelectedCategory(adapterPosition)
            }
        }
    }
}
