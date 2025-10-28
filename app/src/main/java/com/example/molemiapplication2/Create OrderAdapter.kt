package com.example.molemiapplication2.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.molemiapplication2.R
import com.example.molemiapplication2.models.Order

class OrderAdapter(private val orderList: List<Order>) :
    RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    inner class OrderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvProduceName: TextView = itemView.findViewById(R.id.tvOrderProduce)
        val tvQuantity: TextView = itemView.findViewById(R.id.tvOrderQuantity)
        val tvBuyer: TextView = itemView.findViewById(R.id.tvBuyerName)
        val tvStatus: TextView = itemView.findViewById(R.id.tvOrderStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order, parent, false)
        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val order = orderList[position]
        holder.tvProduceName.text = order.produceName
        holder.tvQuantity.text = "Qty: ${order.quantity}"
        holder.tvBuyer.text = "Buyer: ${order.buyerName}"
        holder.tvStatus.text = "Status: ${order.status}"
    }

    override fun getItemCount(): Int = orderList.size
}
