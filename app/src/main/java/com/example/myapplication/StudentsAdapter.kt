package com.example.myapplication

import android.app.AlertDialog
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import kotlinx.android.synthetic.main.item_layout.view.*

class StudentsAdapter(context: Context, private val objects: MutableList<StudentsModel>) :
    ArrayAdapter<StudentsModel>(context, R.layout.item_layout, objects) {
        lateinit var Student:SchoolDatabase
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        Student= SchoolDatabase(context)
        val d=getItem(position)

        val l=LayoutInflater.from(context)
        val view=l.inflate(R.layout.item_layout,parent,false)
        view.textView6.text= d!!.name

        if (d.average!! >= 65 && d.exam!! >= 50) {
            view.textView5.text = "مقبول"
        } else {
            view.textView5.text = "غير مقبول"
        }
            view.imageView3.setOnClickListener {
                val intent=Intent(context,DetailsActivity::class.java)
                context.startActivity(intent)
            }
        view.imageView3.setOnClickListener {
            val intent = Intent(context, DetailsActivity::class.java).apply {
                putExtra("id", d.id)
                putExtra("name", d.name)
                putExtra("address", d.address)
                putExtra("average", d.average)
                putExtra("exam", d.exam)
            }
            context.startActivity(intent)
        }

                view.imageView2.setOnClickListener {
                    val builde = AlertDialog.Builder(context)
                    builde.setTitle("تنبيه")
                    builde.setMessage("هل انت متاكد من الحذف؟")
                    builde.setPositiveButton("نعم"){_:DialogInterface, _:Int ->
                        Student.delete(d!!.id!!)
                        objects.removeAt(position)
                        notifyDataSetChanged()
                    }
                    builde.setNeutralButton("لا"){_:DialogInterface,_:Int ->}
                    val dialog=builde.create()
                    dialog.show()
                }

        return view
    }
}