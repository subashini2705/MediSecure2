package com.example.medisecure.ui

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.medisecure.R
import com.example.medisecure.model.Medicine

class MedicineAdapter(
    private val context: Context,
    private var list: List<Medicine>,
    private val onClick: (Medicine) -> Unit
) : RecyclerView.Adapter<MedicineAdapter.VH>() {

    inner class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.tvMedName)
        val desc: TextView = itemView.findViewById(R.id.tvMedDesc)
        val price: TextView = itemView.findViewById(R.id.tvMedPrice)
        val buyBtn: Button? = itemView.findViewById(R.id.btnBuyItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(context).inflate(R.layout.item_medicine, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val m = list[position]
        holder.name.text = m.name
        holder.desc.text = listOfNotNull(
            m.dosage.takeIf { it.isNotBlank() },
            m.description.takeIf { it.isNotBlank() }
        ).joinToString(" • ")

        holder.price.text = "₹ ${"%.2f".format(m.price)}"

        // click handlers
        holder.itemView.setOnClickListener { onClick(m) }
        holder.buyBtn?.setOnClickListener { onClick(m) }
    }

    override fun getItemCount(): Int = list.size

    fun update(newList: List<Medicine>) {
        list = newList
        notifyDataSetChanged()
    }
}
