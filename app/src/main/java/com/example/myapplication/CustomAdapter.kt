package com.example.myapplication

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import kotlinx.android.synthetic.main.item_layout.view.*

 class CustomAdapter(context: Context, private val objects: Array<out String>,private val images:Array<out Int> ) :
    ArrayAdapter<String>(context, R.layout.item_layout, objects) {
    @SuppressLint("ViewHolder")
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        
        val l=LayoutInflater.from(context)
        val view=l.inflate(R.layout.item_layout,parent,false)

        view.textView.text=objects[position]

        view.imageView2.setImageResource(images[position])
        
        return view
    }
}