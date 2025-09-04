package com.example.tummyfoods.other.items

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.tummyfoods.R
import com.example.tummyfoods.other.details.Order

class OrderAdapter(
    private var orders: List<Order>,
    private val onOrderClick: (Order) -> Unit
) : RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    fun updateOrders(newOrders: List<Order>) {
        orders = newOrders
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order, parent, false)
        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        holder.bind(orders[position])
    }

    override fun getItemCount(): Int = orders.size

    inner class OrderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvOrderId: TextView = itemView.findViewById(R.id.tvOrderId)
        private val tvRestaurantName: TextView = itemView.findViewById(R.id.tvRestaurantName)
        private val tvOrderItems: TextView = itemView.findViewById(R.id.tvOrderItems)
        private val tvTotalAmount: TextView = itemView.findViewById(R.id.tvTotalAmount)
        private val tvOrderStatus: TextView = itemView.findViewById(R.id.tvOrderStatus)
        private val tvOrderDate: TextView = itemView.findViewById(R.id.tvOrderDate)
        private val tvDeliveryAddress: TextView = itemView.findViewById(R.id.tvDeliveryAddress)
        private val tvEstimatedDelivery: TextView = itemView.findViewById(R.id.tvEstimatedDelivery)
        private val orderContainer: LinearLayout = itemView.findViewById(R.id.orderContainer)

        fun bind(order: Order) {
            tvOrderId.text = "Order #${order.id}"
            tvRestaurantName.text = order.restaurantName
            tvOrderItems.text = order.items.joinToString(", ")
            tvTotalAmount.text = order.totalAmount
            tvOrderStatus.text = getDisplayStatus(order.status)
            tvOrderDate.text = order.orderDate
            tvDeliveryAddress.text = order.deliveryAddress
            tvEstimatedDelivery.text = order.estimatedDelivery

            tvOrderStatus.setBackgroundResource(getStatusBackground(order.status))

            orderContainer.setOnClickListener {
                onOrderClick(order)
            }
        }

        private fun getDisplayStatus(status: String): String {
            return when (status) {
                "preparing" -> "Preparing"
                "on_the_way" -> "On the Way"
                "delivered" -> "Delivered"
                "cancelled" -> "Cancelled"
                else -> status.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
            }
        }

        private fun getStatusBackground(status: String): Int {
            return when (status) {
                "preparing" -> R.drawable.status_preparing_bg
                "on_the_way" -> R.drawable.status_ontheway_bg
                "delivered" -> R.drawable.status_delivered_bg
                "cancelled" -> R.drawable.status_cancelled_bg
                else -> R.drawable.status_preparing_bg
            }
        }
    }
}
