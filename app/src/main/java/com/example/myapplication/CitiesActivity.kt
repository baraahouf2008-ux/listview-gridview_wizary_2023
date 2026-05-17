package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import kotlinx.android.synthetic.main.activity_cities.*

class CitiesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cities)

        val cities = arrayOf(
            "القدس",
            "رام الله",
            "نابلس",
            "جنين",
            "طولكرم"
        )
        val images = arrayOf(
            R.drawable.img,
            R.drawable.img_3,
            R.drawable.img_2,
            R.drawable.img_1,
            R.drawable.img_4
        )
        val m= CustomAdapter(this,cities,images)
        grid.adapter=m

        grid.setOnItemClickListener { adapterView, view, i, l ->
            val a=adapterView.getItemAtPosition(i)
            Toast.makeText(this,"اسم المدينة:$a",Toast.LENGTH_SHORT).show()

        }
    }
}