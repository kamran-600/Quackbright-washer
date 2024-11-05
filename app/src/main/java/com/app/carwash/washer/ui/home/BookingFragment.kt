package com.app.carwash.washer.ui.home

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.app.carwash.washer.R
import com.app.carwash.washer.databinding.FragmentBookingBinding
import com.app.carwash.washer.ViewModel.M1ViewModel
import com.app.carwash.washer.adapter.AdditionaItemAdapter
import com.app.carwash.washer.adapter.CarToWashAdapter
import com.app.carwash.washer.adapter.PastAdapter
import com.app.carwash.washer.adapter.StatusItemAdapter
import com.app.carwash.washer.adapter.UpComingAdapter
import com.app.carwash.washer.adapter.UploadImageAdapter
import com.app.carwash.washer.adapter.VehicleToWashAdapter
import com.app.carwash.washer.chat.ChatActivity
import com.app.carwash.washer.databinding.MediaDialogBinding
import com.app.carwash.washer.ui.additonal_item.Additional_items_bottomsheetFragment
import com.app.carwash.washer.util.moveActivityWithNoF
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.bottomsheet.BottomSheetDialog


class BookingFragment : Fragment() {
    lateinit var binding: FragmentBookingBinding
    lateinit var model: M1ViewModel
    private val PICK_IMAGE_REQUEST = 1


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        // Inflate the layout for this fragment
        binding = FragmentBookingBinding.inflate(inflater, container, false)


        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView()
        initControl()
        observer()

    }

    private fun observer() {

    }

    private fun initControl() {


        //btn click and ui change
        binding.tvOngoing.setOnClickListener {
            binding.tvOngoing.apply {
                isChecked = true
                setTextColor(ContextCompat.getColor(context, R.color.white))
                binding.tvUpcoming.isChecked = false
                binding.tvPast.isChecked = false
                binding.tvUpcoming.setTextColor(
                    ContextCompat.getColor(
                        context,
                        R.color.project_color
                    )
                )
                binding.tvPast.setTextColor(ContextCompat.getColor(context, R.color.project_color))
                binding.constOngoing.visibility = View.VISIBLE
                binding.rvUpcoming.visibility = View.GONE
                binding.rvPast.visibility = View.GONE
            }
        }
        binding.tvOngoing.performClick()

        binding.tvUpcoming.setOnClickListener {
            binding.tvUpcoming.apply {
                isChecked = true
                setTextColor(ContextCompat.getColor(context, R.color.white))
                binding.tvOngoing.isChecked = false
                binding.tvPast.isChecked = false
                binding.tvOngoing.setTextColor(
                    ContextCompat.getColor(
                        context,
                        R.color.project_color
                    )
                )
                binding.tvPast.setTextColor(ContextCompat.getColor(context, R.color.project_color))
                binding.constOngoing.visibility = View.GONE
                binding.rvUpcoming.visibility = View.VISIBLE
                binding.rvPast.visibility = View.GONE
            }
        }
        binding.tvPast.setOnClickListener {
            binding.tvPast.apply {
                isChecked = true
                setTextColor(ContextCompat.getColor(context, R.color.white))
                binding.tvOngoing.isChecked = false
                binding.tvUpcoming.isChecked = false
                binding.tvUpcoming.setTextColor(
                    ContextCompat.getColor(
                        context,
                        R.color.project_color
                    )
                )
                binding.tvOngoing.setTextColor(
                    ContextCompat.getColor(
                        context,
                        R.color.project_color
                    )
                )
                binding.constOngoing.visibility = View.GONE
                binding.rvUpcoming.visibility = View.GONE
                binding.rvPast.visibility = View.VISIBLE
            }
        }

        // Initialize with tvOngoing selected
        if (arguments?.getString("type") == "completed") {

            (requireActivity() as HomeActivity).binding.bottomNavigationView.menu.findItem(R.id.menu_booking).isChecked =
                true
            binding.tvPast.performClick()
            binding.scrollView.smoothScrollTo(0, 0)
        } else {
            binding.tvOngoing.performClick()
            binding.scrollView.smoothScrollTo(0, 0)
        }


        binding.ivMassage.setOnClickListener {
            moveActivityWithNoF(ChatActivity(), 1)
        }


        binding.btnArrivedtoLocation.setOnClickListener {
            binding.ConstBtns.isVisible = false
            binding.rvCarWash.isVisible = true
            binding.btnCancelBooking.isVisible = true
        }

        //cancle order btn
        binding.btnCancel.setOnClickListener {
            openBottomSheet()
        }
        binding.btnCancelBooking.setOnClickListener {
            openBottomSheet()
        }
        binding.ivCall.setOnClickListener {
            val mobileNo = "tel:9191919191"
            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse(mobileNo)
            }
            startActivity(intent)
        }


    }


    private fun initView() {

        model = ViewModelProvider(this)[M1ViewModel::class.java]

        binding.rvAdditionalItems.adapter = AdditionaItemAdapter()
        binding.rvVehiclesWash.adapter = VehicleToWashAdapter()

        binding.rvCarWash.adapter = CarToWashAdapter(onItemClick = {
            openMediaPicker()
//            val dialogBidnding = MediaDialogBinding.inflate(layoutInflater)
//            BottomSheetDialog(requireContext()).apply {
//                setContentView(dialogBidnding.root)
//                show()
//            }
        })


        binding.rvUpcoming.adapter = UpComingAdapter(requireActivity(), onItemClick = {
            moveActivityWithNoF(BookingDetailActivity(), 702)
        })
        binding.rvPast.adapter = PastAdapter(requireContext(), onItemClicked = {
            moveActivityWithNoF(BookingDetailActivity(), 703)
        })


    }


    private fun openBottomSheet() {
        val bottomSheetFragment = BottomSheetFragment()
        bottomSheetFragment.show(
            requireActivity().supportFragmentManager,
            bottomSheetFragment.tag
        )
    }


//    private fun selectTab(
//        selectedTab: TextView,
//        otherTabs: List<TextView>,
//        visibleView: View,
//        hiddenViews: List<View>
//    ) {
//        // Set color for the selected tab
//        selectedTab.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
//        selectedTab.setBackgroundResource(R.drawable.service_bg_selector) // Optional for highlighting selected tab
//
//        // Set color for the non-selected tabs
//        otherTabs.forEach { tab ->
//            tab.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
//            tab.setBackgroundResource(R.drawable.service_bg_selector) // Optional for resetting background
//        }
//
//        // Show and hide views as necessary
//        visibleView.visibility = View.VISIBLE
//        hiddenViews.forEach { it.visibility = View.GONE }
//    }


    private fun openMediaPicker() {
        val intent = Intent(Intent.ACTION_PICK)
        intent.type = "image/*"
        startActivityForResult(intent, PICK_IMAGE_REQUEST)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == Activity.RESULT_OK) {
            data?.data?.let { imageUri ->

                val imageView: ImageView = view?.findViewById(R.id.imageView) ?: return
                imageView.setImageURI(imageUri)
            }
        }
    }


}