package com.example.madlab

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class PS4Payment:AppCompatActivity(){
    override fun onCreate(b:Bundle?){
        super.onCreate(b)
        setContentView(R.layout.ps4_payment)

        val card=findViewById<EditText>(R.id.card)

        findViewById<Button>(R.id.pay).setOnClickListener{
            Toast.makeText(this,"Paid: ${card.text}",Toast.LENGTH_SHORT).show()
        }
    }
}
