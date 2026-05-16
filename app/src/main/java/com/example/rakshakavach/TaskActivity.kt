package com.example.rakshakavach
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity

class TaskActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task)

        val spinner = findViewById<Spinner>(R.id.taskSpinner)
        val continueBtn = findViewById<Button>(R.id.continueBtn)

        val tasks = arrayOf(
            "Welding",
            "Construction",
            "Electrical Work",
            "Digging"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            tasks
        )

        spinner.adapter = adapter
        continueBtn.setOnClickListener {

            startActivity(
                Intent(this, ChecklistActivity::class.java)
            )

        }
    }
}