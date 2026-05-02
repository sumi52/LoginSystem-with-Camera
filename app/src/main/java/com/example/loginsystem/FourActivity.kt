package com.example.loginsystem

import android.graphics.Bitmap
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class FourActivity : AppCompatActivity() {

    private lateinit var btnCapture: Button
    private lateinit var imageView: ImageView


    private val cameraLauncher =
        registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap: Bitmap? ->
            bitmap?.let {
                imageView.setImageBitmap(it)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_four)

        btnCapture = findViewById(R.id.btnCapture)
        imageView = findViewById(R.id.imageView)

        btnCapture.setOnClickListener {
            cameraLauncher.launch(null)
        }
    }
}
