package com.app.carwash.washer.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.carwash.washer.databinding.VichelesWashItemBinding


class VehicleToWashAdapter : RecyclerView.Adapter<VehicleToWashAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: VichelesWashItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            VichelesWashItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun getItemCount(): Int = 2

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
    }
}