package com.example.rakshakavach

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        window.decorView.postDelayed({

            startActivity(Intent(this, HomeActivity::class.java))
            finish()

        }, 2000)
    }
}