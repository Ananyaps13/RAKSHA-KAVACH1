package com.example.rakshakavach

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val riskText = findViewById<TextView>(R.id.riskText)
        val scoreText = findViewById<TextView>(R.id.scoreText)

        val risk = intent.getStringExtra("risk")
        val score = intent.getIntExtra("score", 0)

        riskText.text = "Risk Level: $risk"
        scoreText.text = "Safety Score: $score"
    }
}