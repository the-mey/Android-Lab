package com.example.madlab

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class PS2Calculator : AppCompatActivity() {
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        setContentView(R.layout.ps2_calculator)

        val n1=findViewById<EditText>(R.id.n1)
        val n2=findViewById<EditText>(R.id.n2)
        val res=findViewById<TextView>(R.id.result)

        findViewById<Button>(R.id.add).setOnClickListener {
            val a=n1.text.toString().toDoubleOrNull()?:0.0
            val b=n2.text.toString().toDoubleOrNull()?:0.0
            res.text="Result: ${a+b}"
        }
    }
}
