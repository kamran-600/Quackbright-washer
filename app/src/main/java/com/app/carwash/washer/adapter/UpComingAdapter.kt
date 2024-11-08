package com.app.carwash.washer.adapter

import android.content.Context
import android.content.Intent
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.carwash.washer.databinding.UpcomingItemBinding
import com.app.carwash.washer.ui.home.HomeActivity

class UpComingAdapter(val context: Context,  val onItemClick: (Int) -> Unit) :
    RecyclerView.Adapter<UpComingAdapter.ViewHolder>() {

    class ViewHolder(val binding: UpcomingItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            UpcomingItemBinding.inflate(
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
            onItemClick(position)
        }
        holder.binding.btnGoClean.setOnClickListener {
            context.startActivity(Intent(context, HomeActivity::class.java))
        }
    }

}