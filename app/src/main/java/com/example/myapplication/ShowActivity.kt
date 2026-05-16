package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import kotlinx.android.synthetic.main.activity_show.*

class ShowActivity : AppCompatActivity() {

    lateinit var my:SchoolDatabase
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_show)
        my= SchoolDatabase(this)
        show()

    }
    fun show(){
        list.adapter=StudentsAdapter(this,my.show())
    }
    fun search(view: View){
        val search=editTextTextPersonName6.text.toString()
        list.adapter=StudentsAdapter(this,my.research(search))
    }
}