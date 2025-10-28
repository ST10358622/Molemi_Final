package com.example.molemiapplication2.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.molemiapplication2.R
import com.example.molemiapplication2.models.Produce

class ProduceAdapter(private val produceList: List<Produce>) :
    RecyclerView.Adapter<ProduceAdapter.ProduceViewHolder>() {

    inner class ProduceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvProduceName)
        val tvQuantity: TextView = itemView.findViewById(R.id.tvProduceQuantity)
        val tvPrice: TextView = itemView.findViewById(R.id.tvProducePrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProduceViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_produce, parent, false)
        return ProduceViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProduceViewHolder, position: Int) {
        val produce = produceList[position]
        holder.tvName.text = produce.name
        holder.tvQuantity.text = "Qty: ${produce.quantity}"
        holder.tvPrice.text = "Price: \$${produce.price}"
    }

    override fun getItemCount(): Int = produceList.size
}
