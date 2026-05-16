package com.example.myapplication

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Toast
import kotlinx.android.synthetic.main.activity_add.*
import kotlinx.android.synthetic.main.activity_main.*
import kotlinx.android.synthetic.main.activity_show.*

class AddActivity : AppCompatActivity() {
    lateinit var my: SchoolDatabase
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add)
        button4.setOnClickListener {
            val i=Intent(this,MainActivity::class.java)
            startActivity(i)
        }
        my = SchoolDatabase(this)


    }

    fun add(view: View) {
        if (editTextTextPersonName.text.isNotEmpty() && editTextTextPersonName2.text.isNotEmpty() && editTextTextPersonName3.text.isNotEmpty()
            && editTextTextPersonName4.text.isNotEmpty()
        ) {
            val name = editTextTextPersonName.text.toString()
            val address = editTextTextPersonName2.text.toString()
            val average = editTextTextPersonName3.text.toString().toIntOrNull()
            val exam = editTextTextPersonName4.text.toString().toIntOrNull()
            my.add(StudentsModel(null, name, address, average, exam))

        }else {
            Toast.makeText(this,"يرجى ادخال جميع الحقول",Toast.LENGTH_SHORT).show()
        }
    }

}