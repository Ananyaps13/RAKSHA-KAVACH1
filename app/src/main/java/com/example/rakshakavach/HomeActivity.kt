package com.example.rakshakavach

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val startBtn = findViewById<Button>(R.id.startBtn)

        startBtn.setOnClickListener {

            startActivity(Intent(this, TaskActivity::class.java))

        }
    }
}