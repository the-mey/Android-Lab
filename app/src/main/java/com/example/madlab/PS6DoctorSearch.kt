package com.example.madlab

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class PS6DoctorSearch:AppCompatActivity(){
    override fun onCreate(b:Bundle?){
        super.onCreate(b)
        setContentView(R.layout.ps6_doctor_search)

        val doctors=arrayOf("Cardiologist-9999999991",
            "Dentist-9999999992")

        val list=findViewById<ListView>(R.id.list)
        list.adapter=ArrayAdapter(this,
            android.R.layout.simple_list_item_1,doctors)

        list.setOnItemClickListener{_,_,pos,_->
            val num=doctors[pos].split("-")[1]
            startActivity(Intent(Intent.ACTION_DIAL,
                Uri.parse("tel:$num")))
        }
    }
}
