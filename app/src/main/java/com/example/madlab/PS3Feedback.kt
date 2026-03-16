package com.example.madlab

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class PS3Feedback:AppCompatActivity(){
    override fun onCreate(b:Bundle?){
        super.onCreate(b)
        setContentView(R.layout.ps3_feedback)

        val rating=findViewById<RatingBar>(R.id.rating)
        val msg=findViewById<TextView>(R.id.msg)

        rating.setOnRatingBarChangeListener{_,r,_->
            msg.text=when(r.toInt()){
                5->"Awesome"
                4->"Good"
                3->"Satisfied"
                2->"Need improvement"
                else->"Very poor"
            }
        }
    }
}
