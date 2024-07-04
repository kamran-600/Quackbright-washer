package com.user.carwash_washer.ui.home

import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.appcompat.app.AlertDialog
import com.user.carwash_washer.R
import com.user.carwash_washer.databinding.FragmentProfileBinding
import com.user.carwash_washer.ui.login.LoginActivity
import com.user.carwash_washer.ui.my_profile.MyProfileActivity
import com.user.carwash_washer.util.SharedPreferenceUtil
import com.user.carwash_washer.util.showToastF

class ProfileFragment : Fragment(), View.OnClickListener {
    lateinit var binding: FragmentProfileBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView()
        initControl()
        observer()
    }

    private fun initView() {

    }

    private fun initControl() {
        binding.tvMyProfile.setOnClickListener(this)
        binding.tvLogout.setOnClickListener(this)
    }

    private fun observer() {

    }

    override fun onClick(v: View?) {
        when (v?.id) {
            R.id.tvMyProfile -> {
                startActivity(Intent(requireContext(), MyProfileActivity::class.java))
            }
            R.id.tvLogout -> {
                showDialogLogOut()

            }
        }
    }

    fun showDialogLogOut() {
        val dialogLayout = LayoutInflater.from(context).inflate(R.layout.logout_dailog, null)
        val myyesButton = dialogLayout.findViewById<Button>(R.id.myyesButton)
        val myNoButton = dialogLayout.findViewById<Button>(R.id.myNoButton)
        val myBuilder = AlertDialog.Builder(requireContext(), 0).create()
        myBuilder.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        myBuilder.apply {
            setView(dialogLayout)
            setCancelable(false)
        }.show()
        myyesButton.setOnClickListener {
            SharedPreferenceUtil.getInstance(requireContext()).isUserLogin = 0
            startActivity(Intent(requireContext(), LoginActivity::class.java))
            showToastF("Logout Successfully")
            myBuilder.apply { dismiss() }
            requireActivity().finishAffinity()
        }
        myNoButton.setOnClickListener { myBuilder.apply { dismiss() } }

    }



}