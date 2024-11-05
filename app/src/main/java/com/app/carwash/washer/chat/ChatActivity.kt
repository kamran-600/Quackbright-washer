package com.app.carwash.washer.chat

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.view.View
import android.widget.ImageView
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.FileProvider
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.carwash.washer.R
import com.app.carwash.washer.adapter.ChatAdapter
import com.app.carwash.washer.base.BaseActivity
import com.app.carwash.washer.databinding.ActivityChatBinding
import com.app.carwash.washer.databinding.MediaDialogBinding
import com.app.carwash.washer.util.statusBarTransparentWithBlackIcons
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ChatActivity : BaseActivity() {
    private lateinit var binding: ActivityChatBinding
    lateinit var dialogBinding: MediaDialogBinding
    private val PICK_IMAGE_REQUEST = 1
    private val REQUEST_IMAGE_CAPTURE = 1
    private lateinit var photoUri: Uri

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChatBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.navigationBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }



        statusBarTransparentWithBlackIcons()
        binding.btnSend.adjustButtonWhenKeyboardIsVisible(binding.constMsg)
        initControl()
        initViews()

    }

    override fun initViews() {
        binding.rvChat.adapter = ChatAdapter()
    }

    override fun initControl() {
        binding.ivBack.setOnClickListener {
            finish()
        }
        binding.ivCamera.setOnClickListener {
            openMediaDialog()
        }


    }

    private fun openMediaDialog() {
        dialogBinding = MediaDialogBinding.inflate(layoutInflater)
        val builder = MaterialAlertDialogBuilder(this)
        builder.setView(dialogBinding.root)
        val dialog = builder.create()
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent);
        dialog.show()

        //openCamera()
        dialogBinding.constCamera.setOnClickListener {
            dialog.dismiss()
        }

        dialogBinding.constGallery.setOnClickListener {
            dialog.dismiss()
            openMediaPicker()
        }

    }


    private fun View.adjustButtonWhenKeyboardIsVisible(bottomView: View) {

        // It is for only (Api level 21) and above
        ViewCompat.setOnApplyWindowInsetsListener(this) { _, insets ->
            val imeVisible = insets.isVisible(WindowInsetsCompat.Type.ime())
            val imeHeight = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom

            if (imeVisible) {
                bottomView.translationY = -imeHeight.toFloat()
            } else {
                bottomView.translationY = 0f
            }
            insets
        }

    }


    private fun openMediaPicker() {
        val intent = Intent(Intent.ACTION_PICK)
        intent.type = "image/*"
        startActivityForResult(intent, PICK_IMAGE_REQUEST)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == Activity.RESULT_OK) {
            data?.data?.let { imageUri ->
                //imageView.setImageURI(imageUri)
            }
        }
    }


}