package com.example.madlab

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.ps2).setOnClickListener {
            startActivity(Intent(this, PS2Calculator::class.java))
        }
        findViewById<Button>(R.id.ps3).setOnClickListener {
            startActivity(Intent(this, PS3Feedback::class.java))
        }
        findViewById<Button>(R.id.ps4).setOnClickListener {
            startActivity(Intent(this, PS4Payment::class.java))
        }
        findViewById<Button>(R.id.ps5).setOnClickListener {
            startActivity(Intent(this, PS5Registration::class.java))
        }
        findViewById<Button>(R.id.ps6).setOnClickListener {
            startActivity(Intent(this, PS6DoctorSearch::class.java))
        }
    }
}
