package com.app.carwash.washer.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.carwash.washer.databinding.StatusItemBinding

class StatusItemAdapter(val onItemClick: (position: Int, statusValue: String) -> Unit) :
    RecyclerView.Adapter<StatusItemAdapter.ViewHolder>() {
    val itemList = listOf(
        "Go Clean",
        "Arrived",
        "Quacking",
        "Bright"
    )

    inner class ViewHolder(val binding: StatusItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            StatusItemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun getItemCount(): Int {
        return itemList.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        with(holder.binding) {
            tvStatusItem.text = itemList[position]
            root.setOnClickListener {
                onItemClick(position, holder.binding.tvStatusItem.text.toString())
            }
        }

    }
}