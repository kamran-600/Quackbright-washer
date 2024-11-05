package com.app.carwash.washer.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.carwash.washer.databinding.CancleReasonItemBinding

class CancleBookingReasonAdapter : RecyclerView.Adapter<CancleBookingReasonAdapter.ViewHolder>() {
    class ViewHolder(val binding: CancleReasonItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            CancleReasonItemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun getItemCount(): Int {
        return 5
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

    }
}