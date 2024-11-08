package com.app.carwash.washer.adapter

import android.content.Intent
import android.provider.MediaStore
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.app.ActivityCompat.startActivityForResult
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView
import com.app.carwash.washer.databinding.CarWashItemBinding

class CarToWashAdapter(val onItemClick: (position: Int) -> Unit) :
    RecyclerView.Adapter<CarToWashAdapter.ViewHolder>() {


    class ViewHolder(val binding: CarWashItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            CarWashItemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun getItemCount(): Int = 2

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        with(holder.binding) {
            tvStatusItem.setOnClickListener {
                rvStatus.isVisible = !rvStatus.isVisible
                rvStatus.adapter = StatusItemAdapter(onItemClick = { position, statusValue ->
                    rvStatus.isVisible = false
                    tvStatusItem.text = statusValue
                })
            }
            rvUploadedImgBefore.adapter = UploadImageAdapter()
            btnUploadAfterImages.setOnClickListener { onItemClick(position) }

        }


    }


}