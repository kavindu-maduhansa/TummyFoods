package com.example.tummyfoods.UI

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.bumptech.glide.request.RequestOptions
import com.example.tummyfoods.R

class FoodAd(
    private var foodItems: List<FoodItem>,
    private val onItemClick: (FoodItem) -> Unit
) : RecyclerView.Adapter<FoodAd.FoodViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_food, parent, false)
        return FoodViewHolder(view)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        holder.bind(foodItems[position])
    }

    override fun getItemCount(): Int = foodItems.size

    fun updateItems(newItems: List<FoodItem>) {
        foodItems = newItems
        notifyDataSetChanged()
    }

    inner class FoodViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val ivFoodImage: ImageView = itemView.findViewById(R.id.ivFoodImage)
        private val tvFoodName: TextView = itemView.findViewById(R.id.tvFoodName)
        private val tvRestaurantName: TextView = itemView.findViewById(R.id.tvRestaurantName)
        private val tvPrice: TextView = itemView.findViewById(R.id.tvPrice)
        private val tvRating: TextView = itemView.findViewById(R.id.tvRating)
        private val btnFavorite: ImageButton = itemView.findViewById(R.id.btnFavorite)

        fun bind(foodItem: FoodItem) {

            loadFoodImage(foodItem)
            
            tvFoodName.text = foodItem.name
            tvRestaurantName.text = foodItem.restaurantName
            tvPrice.text = foodItem.price
            tvRating.text = foodItem.rating.toString()


            updateFavoriteIcon(foodItem.isFavorite)


            itemView.setOnClickListener { onItemClick(foodItem) }
            
            btnFavorite.setOnClickListener {
                foodItem.isFavorite = !foodItem.isFavorite
                updateFavoriteIcon(foodItem.isFavorite)
                
                val message = if (foodItem.isFavorite) {
                    "${foodItem.name} added to favorites"
                } else {
                    "${foodItem.name} removed from favorites"
                }
                Toast.makeText(itemView.context, message, Toast.LENGTH_SHORT).show()
            }
        }

        private fun loadFoodImage(foodItem: FoodItem) {
            val requestOptions = RequestOptions()
                .placeholder(R.drawable.placeholder_food) // Placeholder while loading
                .error(R.drawable.placeholder_food) // Error image if loading fails
                .transform(RoundedCorners(16)) // Rounded corners

            when {
                !foodItem.imageUrl.isNullOrEmpty() -> {
                    Glide.with(itemView.context)
                        .load(foodItem.imageUrl)
                        .apply(requestOptions)
                        .into(ivFoodImage)
                }
                foodItem.imageRes != null -> {
                    Glide.with(itemView.context)
                        .load(foodItem.imageRes)
                        .apply(requestOptions)
                        .into(ivFoodImage)
                }
                else -> {
                    ivFoodImage.setImageResource(R.drawable.placeholder_food)
                }
            }
        }

        private fun updateFavoriteIcon(isFavorite: Boolean) {
            if (isFavorite) {
                btnFavorite.setImageResource(R.drawable.ic_heart_filled)
                btnFavorite.setColorFilter(itemView.context.getColor(R.color.accent))
            } else {
                btnFavorite.setImageResource(R.drawable.ic_heart_outline)
                btnFavorite.setColorFilter(itemView.context.getColor(R.color.muted))
            }
        }
    }
}
