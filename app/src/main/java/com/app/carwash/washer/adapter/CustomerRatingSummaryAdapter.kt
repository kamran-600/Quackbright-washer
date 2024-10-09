package com.app.carwash.washer.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.carwash.washer.databinding.CustomerRatingSummaryItemBinding

class CustomerRatingSummaryAdapter : RecyclerView.Adapter<CustomerRatingSummaryAdapter.ViewHolder>() {


    inner class ViewHolder(val binding : CustomerRatingSummaryItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = CustomerRatingSummaryItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

    }

    override fun getItemCount(): Int {
        return 10
    }

}