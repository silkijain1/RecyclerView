package com.example.recyclerview

import android.app.Activity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.imageview.ShapeableImageView

class MyAdapter(var newsArrayList: ArrayList<News>, var context : Activity) :
    RecyclerView.Adapter<MyAdapter.MyViewHolder>() {

    private lateinit var myListener: onItemClickListener
    interface onItemClickListener {
        fun onItemClick(position: Int)
    }

    fun setOnItemClickListener(listener: onItemClickListener){
        myListener = listener
    }

    //To create new view instance when layout manage fails to find a suitable view for each item
    override fun onCreateViewHolder(
        p0: ViewGroup,
        p1: Int
    ): MyAdapter.MyViewHolder {
        val itemView = LayoutInflater.from(p0.context).inflate(R.layout.each_row, p0, false)
        return MyViewHolder(itemView, myListener)
    }

    //populate items with data
    override fun onBindViewHolder(p0: MyAdapter.MyViewHolder, p1: Int) {
        val currentItem = newsArrayList[p1]
        p0.hTitle.text = currentItem.newsHeading
        p0.hImage.setImageResource(currentItem.newsImage)
    }

    //How many list items are present in array
    override fun getItemCount(): Int {
        return newsArrayList.size
    }

    //It holds the views so views are not created everytime so memory can be saved.
    class MyViewHolder(itemView : View, listener: onItemClickListener) : RecyclerView.ViewHolder(itemView) {
        val hTitle = itemView.findViewById<TextView>(R.id.headingTitle)
        val hImage = itemView.findViewById<ShapeableImageView>(R.id.headingImage)

        init{
            itemView.setOnClickListener {

                listener.onItemClick(adapterPosition)
            }
        }
    }
}