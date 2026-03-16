package com.example.madlab

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class PS5Registration:AppCompatActivity(){
    override fun onCreate(b:Bundle?){
        super.onCreate(b)
        setContentView(R.layout.ps5_registration)

        val name=findViewById<EditText>(R.id.name)

        findViewById<Button>(R.id.submit).setOnClickListener{
            Toast.makeText(this,"Registered: ${name.text}",Toast.LENGTH_SHORT).show()
        }
    }
}
