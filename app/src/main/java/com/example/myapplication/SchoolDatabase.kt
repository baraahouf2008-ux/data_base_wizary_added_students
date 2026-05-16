package com.example.myapplication

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper


class SchoolDatabase (context: Context):SQLiteOpenHelper(context, DATABASE_NAME,null, VERSION) {

    override fun onCreate(p0: SQLiteDatabase?) {
        p0!!.execSQL(CREATE_TABLE)
    }

    override fun onUpgrade(p0: SQLiteDatabase?, p1: Int, p2: Int) {
        p0!!.execSQL("drop table if exists $DATABASE_TABLE_NAME")
        onCreate(p0)
    }

    companion object{
        val DATABASE_NAME="school.db"
        val DATABASE_TABLE_NAME="students"
        val KEY_ID="id"
        val NAME_SCHOOL="name"
        val ADDRESS_SCHOOL="address"
        val AVERAGE_SCHOOL="average"
        val EXAM_SCHOOL="exam"
        val VERSION=345
        val CREATE_TABLE="CREATE TABLE $DATABASE_TABLE_NAME ($KEY_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$NAME_SCHOOL TEXT NOT NULL, " + "$ADDRESS_SCHOOL TEXT NOT NULL, " + "$AVERAGE_SCHOOL INTEGER, " + "$EXAM_SCHOOL INTEGER);"
    }

    fun add(d:StudentsModel) {
        val db = this.writableDatabase
        val values = ContentValues()
        values.apply {
            put(NAME_SCHOOL, d.name)
            put(ADDRESS_SCHOOL, d.address)
            put(AVERAGE_SCHOOL, d.average)
            put(EXAM_SCHOOL, d.exam)
            db.insert(DATABASE_TABLE_NAME, null, values)
            db.close()
        }
    }
        fun delete(s:Int){
            val db=writableDatabase
            db.execSQL("delete from $DATABASE_TABLE_NAME where $KEY_ID=\"$s\";")
        }
        @SuppressLint("Range")
        fun show():MutableList<StudentsModel>{
            val array=ArrayList<StudentsModel>()
            val db=writableDatabase
            val q="select * from $DATABASE_TABLE_NAME"
            val c=db.rawQuery(q,null)

            if (c.moveToFirst()){
                do {
                    val id=c.getInt(c.getColumnIndex(KEY_ID))
                    val name =c.getString(c.getColumnIndex(NAME_SCHOOL))
                    val address=c.getString(c.getColumnIndex(ADDRESS_SCHOOL))
                    val average=c.getInt(c.getColumnIndex(AVERAGE_SCHOOL))
                    val exam=c.getInt(c.getColumnIndex(EXAM_SCHOOL))
                    array.add(StudentsModel(id,name, address, average, exam))

                }while (c.moveToNext())
            }
            c.close()
            db.close()
            return array
        }
    @SuppressLint("Range")
    fun research(name:String):MutableList<StudentsModel>{
        val array=ArrayList<StudentsModel>()
        val db=writableDatabase
        val q="select * from $DATABASE_TABLE_NAME where $NAME_SCHOOL=\"$name\";"
        val c=db.rawQuery(q,null)

        if (c.moveToFirst()){
            do {
                val id=c.getInt(c.getColumnIndex(KEY_ID))
                val name =c.getString(c.getColumnIndex(NAME_SCHOOL))
                val address=c.getString(c.getColumnIndex(ADDRESS_SCHOOL))
                val average=c.getInt(c.getColumnIndex(AVERAGE_SCHOOL))
                val exam=c.getInt(c.getColumnIndex(EXAM_SCHOOL))
                array.add(StudentsModel(id, name, address, average, exam))


            }while (c.moveToNext())

        }
c.close()
        db.close()
        return array
    }

}