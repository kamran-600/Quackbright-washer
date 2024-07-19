package com.user.carwash_washer.ui.language

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.content.ContextCompat
import androidx.core.content.res.ResourcesCompat
import androidx.core.view.isVisible
import com.karumi.dexter.Dexter
import com.karumi.dexter.MultiplePermissionsReport
import com.karumi.dexter.PermissionToken
import com.karumi.dexter.listener.DexterError
import com.karumi.dexter.listener.PermissionRequest
import com.karumi.dexter.listener.multi.MultiplePermissionsListener
import com.user.carwash_washer.R
import com.user.carwash_washer.base.BaseActivity
import com.user.carwash_washer.databinding.ActivityLanguageBinding
import com.user.carwash_washer.ui.login.LoginActivity
import com.user.carwash_washer.ui.splash.SplashActivity
import com.user.carwash_washer.util.SharedPreferenceUtil
import com.user.carwash_washer.util.statusBarTransparentWithBlackIcons

class LanguageActivity : BaseActivity() {
    lateinit var binding: ActivityLanguageBinding
    var language = "ar"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLanguageBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initViews()
        initControl()
        requestPermissions()
        statusBarTransparentWithBlackIcons()
    }

    override fun initViews() {
        language = "ar"
        binding.tvEnglish.text = "Arabic"
        binding.cclSelectLanguage.isVisible = false
        val boldTypeface = ResourcesCompat.getFont(this, R.font.gotham_bold)
        val mediumTypeface = ResourcesCompat.getFont(this, R.font.gotham_book)
        binding.tvEnglishLanguage.typeface = mediumTypeface
        binding.tvUrduLanguage.typeface = mediumTypeface
        binding.tvArabicLanguage.typeface = boldTypeface

    }

    override fun initControl() {
        binding.imgDropDown.setOnClickListener {
            if (binding.cclSelectLanguage.isVisible) {
                binding.cclSelectLanguage.isVisible = false
            } else {
                binding.cclSelectLanguage.isVisible = true
            }
        }
        binding.tvEnglishLanguage.setOnClickListener {
            language = "en"
            binding.tvEnglish.text = "English"
            binding.cclSelectLanguage.isVisible = false
            val boldTypeface = ResourcesCompat.getFont(this, R.font.gotham_bold)
            val mediumTypeface = ResourcesCompat.getFont(this, R.font.gotham_book)
            binding.tvEnglishLanguage.typeface = boldTypeface
            binding.tvUrduLanguage.typeface = mediumTypeface
            binding.tvArabicLanguage.typeface = mediumTypeface


        }
        binding.tvUrduLanguage.setOnClickListener {
            language = "ur"
            binding.tvEnglish.text = "Urdu"
            binding.cclSelectLanguage.isVisible = false
            val boldTypeface = ResourcesCompat.getFont(this, R.font.gotham_bold)
            val mediumTypeface = ResourcesCompat.getFont(this, R.font.gotham_book)
            binding.tvEnglishLanguage.typeface = mediumTypeface
            binding.tvUrduLanguage.typeface = boldTypeface
            binding.tvArabicLanguage.typeface = mediumTypeface

        }
        binding.tvArabicLanguage.setOnClickListener {
            language = "ar"
            binding.tvEnglish.text = "Arabic"
            binding.cclSelectLanguage.isVisible = false
            val boldTypeface = ResourcesCompat.getFont(this, R.font.gotham_bold)
            val mediumTypeface = ResourcesCompat.getFont(this, R.font.gotham_book)
            binding.tvEnglishLanguage.typeface = mediumTypeface
            binding.tvUrduLanguage.typeface = mediumTypeface
            binding.tvArabicLanguage.typeface = boldTypeface

        }
        binding.tvContinue.setOnClickListener {
            if (hasPermissions()) {
                if (language == "ar") {
                    startActivity(Intent(this, LoginActivity::class.java))
                    SharedPreferenceUtil.getInstance(this).isLanguageSelected = 2
                    finish()
                } else if (language == "en") {
                    startActivity(Intent(this, SplashActivity::class.java))
                    SharedPreferenceUtil.getInstance(this).isLanguageSelected = 1
                    finish()
                } else if (language == "ur") {
                    startActivity(Intent(this, SplashActivity::class.java))
                    SharedPreferenceUtil.getInstance(this).isLanguageSelected = 3
                    finish()
                }
            } else {
                requestPermissions()
            }

        }
    }

    private fun requestPermissions() {
        Dexter.withActivity(this).withPermissions(
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.POST_NOTIFICATIONS, // This is not a standard Android permission
            //Manifest.permission.BIND_NOTIFICATION_LISTENER_SERVICE // Notification permission
        ).withListener(object : MultiplePermissionsListener {
            override fun onPermissionsChecked(multiplePermissionsReport: MultiplePermissionsReport) {
                if (multiplePermissionsReport.areAllPermissionsGranted()) {
                    // All permissions are granted, proceed with your logic
                    //   showToast("All permissions granted")
                    // Proceed with your logic here
                } else {
                    // Handle case where not all permissions are granted
                    // showToast("Not all permissions granted")

                    if (multiplePermissionsReport.isAnyPermissionPermanentlyDenied) {
                        // Handle permanently denied permissions, e.g., showSettingsDialog()
                        showSettingsDialog()
                    }
                }
            }

            override fun onPermissionRationaleShouldBeShown(
                list: List<PermissionRequest?>?, permissionToken: PermissionToken
            ) {
                permissionToken.continuePermissionRequest()
            }
        }).withErrorListener { error: DexterError? ->
            Toast.makeText(applicationContext, "Error occurred!", Toast.LENGTH_SHORT).show()
        }.onSameThread().check()
    }

    private fun showSettingsDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Permissions Required")
        builder.setMessage("This app requires Location and Notification permissions to function properly. You can grant them in the app settings.")

        // Open app settings when the dialog positive button is clicked
        builder.setPositiveButton("GOTO SETTINGS") { dialog, which ->
            dialog.cancel()
            openSettings()
        }

        // Cancel the dialog and handle the consequences when the dialog negative button is clicked
        builder.setNegativeButton("Cancel") { dialog, which ->
            dialog.cancel()
            // Handle further operations or show another dialog
        }

        builder.show()
    }

    private fun openSettings() {
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS)
        val uri = Uri.fromParts("package", packageName, null)
        intent.data = uri
        startActivityForResult(intent, 101)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 101) {
            // Check if permissions are granted after returning from settings
            if (hasPermissions()) {
                // Permissions are granted, proceed with your app logic
                // Update UI or perform necessary actions
            } else {

                // Permissions are still not granted, handle this case if needed
                // In this case, you may choose to request permissions again
                requestPermissions()
            }
        }
    }

    private fun hasPermissions(): Boolean {
        return (ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
                && ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
                && ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.POST_NOTIFICATIONS
        ) == PackageManager.PERMISSION_GRANTED)
        //  && ContextCompat.checkSelfPermission(this, Manifest.permission.BIND_NOTIFICATION_LISTENER_SERVICE) == PackageManager.PERMISSION_GRANTED)
    }

}