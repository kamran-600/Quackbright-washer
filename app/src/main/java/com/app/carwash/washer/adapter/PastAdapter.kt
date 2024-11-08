package com.app.carwash.washer.adapter

import android.content.Context
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.carwash.washer.databinding.PastItemBinding

class PastAdapter(val context: Context, val onItemClicked: (Int) -> Unit) :
    RecyclerView.Adapter<PastAdapter.ViewHolder>() {


    class ViewHolder(val binding: PastItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            PastItemBinding.inflate(
                android.view.LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun getItemCount(): Int {
        return 5
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.root.setOnClickListener {
            onItemClicked(position)
        }
    }
}