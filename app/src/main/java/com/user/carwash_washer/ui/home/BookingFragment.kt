package com.user.carwash_washer.ui.home

import android.os.Bundle
import android.os.CountDownTimer
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.user.carwash_washer.R
import com.user.carwash_washer.ViewModel.M1ViewModel
import com.user.carwash_washer.databinding.FragmentBookingBinding
import com.user.carwash_washer.util.ErrorUtil
import com.user.carwash_washer.util.ProgressDialogUtils
import com.user.carwash_washer.util.SharedPreferenceUtil
import com.user.carwash_washer.util.showToastF

class BookingFragment : Fragment() {
    lateinit var binding: FragmentBookingBinding
    lateinit var model: M1ViewModel
    private var countDownTimer: CountDownTimer? = null
    private var timerRunning = false



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? {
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

    private fun initView() {
        model = ViewModelProvider(this)[M1ViewModel::class.java]
        model.GetProfileApi(access_token = SharedPreferenceUtil.getInstance(requireContext()).accessToken)
        // Initialize timer based on current status
        when (SharedPreferenceUtil.getInstance(requireContext()).isSelectedStatus) {
            1 -> {
                binding.tvAvailable.text = "Available"
                resumeTimer()
            }

            2 -> {
                binding.tvAvailable.text = "Break"
                pauseTimer()
            }

            3 -> {
                binding.tvAvailable.text = "Busy"
                pauseTimer()
            }

            4 -> {
                binding.tvAvailable.text = "Offline"
                pauseTimer()
            }
        }



    }

    private fun initControl() {
        binding.tvAvailable.setOnClickListener {
            if (!binding.cclSelectWasherStatus.isVisible) {
                binding.cclSelectWasherStatus.isVisible = true
            } else {
                binding.cclSelectWasherStatus.isVisible = false
            }

        }
        binding.tvAvailableStatus.setOnClickListener {
            binding.cclSelectWasherStatus.isVisible = false
            binding.tvAvailable.text = "Available"
            if (SharedPreferenceUtil.getInstance(requireContext()).isSelectedStatus!=1)
            {
                model.UpdateStatusApi(
                    access_token = SharedPreferenceUtil.getInstance(requireContext()).accessToken,
                    washer_status = 1
                )
                startTimer()

            }
        }
        binding.tvBreakStatus.setOnClickListener {
            binding.cclSelectWasherStatus.isVisible = false
            binding.tvAvailable.text = "Break"
            if (SharedPreferenceUtil.getInstance(requireContext()).isSelectedStatus!=2)
            {
                model.UpdateStatusApi(
                    access_token = SharedPreferenceUtil.getInstance(requireContext()).accessToken,
                    washer_status = 2
                )
                pauseTimer()

            }

        }
        binding.tvBusy.setOnClickListener {
            binding.cclSelectWasherStatus.isVisible = false
            binding.tvAvailable.text = "Busy"
            if (SharedPreferenceUtil.getInstance(requireContext()).isSelectedStatus!=3)
            {
                model.UpdateStatusApi(
                    access_token = SharedPreferenceUtil.getInstance(requireContext()).accessToken,
                    washer_status = 3
                )
                pauseTimer()

            }

        }
        binding.tvOflineStatus.setOnClickListener {
            binding.cclSelectWasherStatus.isVisible = false
            binding.tvAvailable.text = "Offline"
            if (SharedPreferenceUtil.getInstance(requireContext()).isSelectedStatus!=4)
            {
                model.UpdateStatusApi(
                    access_token = SharedPreferenceUtil.getInstance(requireContext()).accessToken,
                    washer_status = 4
                )
                pauseTimer()

            }

        }

    }

    private fun observer() {
        model.updateStatusResponse.observe(viewLifecycleOwner)
        {
            showToastF(it.message)
            model.GetProfileApi(access_token = SharedPreferenceUtil.getInstance(requireContext()).accessToken)

        }
        model.getProfileResponse.observe(viewLifecycleOwner)
        {
            val profileImage = it.data?.washerData?.profileImage
            if (!profileImage.isNullOrEmpty()) {
                Glide.with(this).load(profileImage).centerCrop()
                    .placeholder(R.drawable.profile_img_bg)
                    .into(binding.imgProfile)
                binding.tvName.text = it?.data.washerData.name
            }
            SharedPreferenceUtil.getInstance(requireContext()).isSelectedStatus =
                it?.data?.washerData?.washerStatus

        }
        model.progress.observe(viewLifecycleOwner) {
            if (it) {
                ProgressDialogUtils.getInstance().hideProgress()
                ProgressDialogUtils.getInstance().showProgress(requireContext(), false)
            } else {
                ProgressDialogUtils.getInstance().hideProgress()
            }
        }
        model.error.observe(viewLifecycleOwner) {
            ErrorUtil.handlerGeneralError(requireContext(), it)
        }

    }


    private fun startTimer() {
        // Calculate total milliseconds for 24 hours
        val millisecondsIn24Hours = 24 * 60 * 60 * 1000

        // countDownTimer?.cancel() // Cancel existing timer if any

        countDownTimer = object : CountDownTimer(millisecondsIn24Hours.toLong(), 1000) {
            var elapsedTime = 0L // Track elapsed time

            override fun onTick(millisUntilFinished: Long) {
                // Increment elapsed time by 1 second
                elapsedTime += 1000

                // Calculate hours, minutes, and seconds from elapsedTime
                val seconds = (elapsedTime / 1000 % 60).toInt()
                val minutes = (elapsedTime / (1000 * 60) % 60).toInt()
                val hours = (elapsedTime / (1000 * 60 * 60) % 24).toInt()

                // Format the time string and set it to tvTimer
                val timeString = String.format("%02d:%02d:%02d", hours, minutes, seconds)
                binding.tvTimer.text = timeString

            }

            override fun onFinish() {
                // Handle timer finish if needed
            }
        }.start() // Start the timer
        timerRunning = true // Mark timer as running
    }

    private fun pauseTimer() {
        timerRunning = false // Pause the timer
    }

    private fun resumeTimer() {
        timerRunning = true // Resume the timer
    }


}