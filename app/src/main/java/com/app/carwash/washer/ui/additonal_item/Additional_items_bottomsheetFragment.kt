package com.app.carwash.washer.ui.additonal_item

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.app.carwash.washer.adapter.AdditionaItemAdapter
import com.app.carwash.washer.databinding.FragmentAdditionalItemsBottomsheetBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class Additional_items_bottomsheetFragment : BottomSheetDialogFragment() {
    private lateinit var binding: FragmentAdditionalItemsBottomsheetBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentAdditionalItemsBottomsheetBinding.inflate(layoutInflater)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvAdditionalItems.adapter = AdditionaItemAdapter()
    }

}