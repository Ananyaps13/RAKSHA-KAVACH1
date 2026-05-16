package com.example.rakshakavach
import android.widget.Toast
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import androidx.appcompat.app.AppCompatActivity

class ChecklistActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checklist)

        val helmet = findViewById<CheckBox>(R.id.helmet)
        val gloves = findViewById<CheckBox>(R.id.gloves)
        val goggles = findViewById<CheckBox>(R.id.goggles)
        val boots = findViewById<CheckBox>(R.id.boots)
        val jacket = findViewById<CheckBox>(R.id.jacket)
        val submitBtn = findViewById<Button>(R.id.submitBtn)

        submitBtn.setOnClickListener {

            var unchecked = 0

            if (!helmet.isChecked) unchecked++
            if (!gloves.isChecked) unchecked++
            if (!goggles.isChecked) unchecked++
            if (!boots.isChecked) unchecked++
            if (!jacket.isChecked) unchecked++

            val risk = when(unchecked) {
                0 -> "Low Risk"
                1 -> "Medium Risk"
                else -> "High Risk"
            }

            val score = 100 - (unchecked * 10)

            val intent = Intent(this, ResultActivity::class.java)

            intent.putExtra("risk", risk)
            intent.putExtra("score", score)

            Toast.makeText(this,
                "Safety Analysis Complete",
                Toast.LENGTH_SHORT).show()
            startActivity(intent)
        }
    }
}