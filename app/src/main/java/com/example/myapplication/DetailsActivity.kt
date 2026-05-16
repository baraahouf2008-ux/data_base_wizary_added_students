package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import kotlinx.android.synthetic.main.activity_add.*
import kotlinx.android.synthetic.main.activity_details.*

class DetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        val int=intent.extras
        textView4.text= int?.get("id").toString()
        textView10.text= int?.get("name").toString()
        textView12.text= int?.get("address").toString()
        textView14.text= int?.get("average").toString()
        textView16.text= int?.get("exam").toString()

    }
}