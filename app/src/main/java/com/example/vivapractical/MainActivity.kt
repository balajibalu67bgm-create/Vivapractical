package com.example.vivapractical

import android.animation.ObjectAnimator
import android.content.Intent
import android.graphics.Path
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    lateinit var btnWebsite: Button
    lateinit var btnAnimation: Button
    lateinit var btnSnake: Button
    lateinit var imgAnim: ImageView
    lateinit var txtSnake: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnWebsite = findViewById(R.id.btnWebsite)
        btnAnimation = findViewById(R.id.btnAnimation)
        btnSnake = findViewById(R.id.btnSnake)
        imgAnim = findViewById(R.id.imgAnim)
        txtSnake = findViewById(R.id.txtSnake)

        // 1️⃣ Open Ganpat University Website
        btnWebsite.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse("https://www.ganpatuniversity.ac.in")
            startActivity(intent)
        }

        // 2️⃣ Frame Animation
        btnAnimation.setOnClickListener {
            imgAnim.setBackgroundResource(R.drawable.frame_anim)
            val anim = imgAnim.background as android.graphics.drawable.AnimationDrawable
            anim.start()
        }

        // 3️⃣ Snake Path Text Animation
        btnSnake.setOnClickListener {
            txtSnake.visibility = View.VISIBLE
            val path = Path().apply {
                moveTo(0f, 0f)
                quadTo(200f, 150f, -200f, 300f)
                quadTo(200f, 450f, -200f, 600f)
            }

            val animator = ObjectAnimator.ofFloat(txtSnake, View.X, View.Y, path)
            animator.duration = 4000
            animator.start()
        }
    }
}
