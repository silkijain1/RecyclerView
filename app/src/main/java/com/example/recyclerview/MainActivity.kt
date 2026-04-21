package com.example.recyclerview

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    lateinit var myRecyclerView: RecyclerView
    lateinit var newsArrayList: ArrayList<News>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        myRecyclerView = findViewById(R.id.recyclerView)

        val newsImageArray = arrayOf(
            R.drawable.img1, R.drawable.img2, R.drawable.img3, R.drawable.img4, R.drawable.img5
        )

        val newsHeadingArray = arrayOf(
            "Exports to the US rose 17.4 per cent month-on-month to 8.02 billion, supported by a cut in tariffs to 10 per cent after a US Supreme Court ruling.",
            "A woman assistant sub-inspector in Punjab's Faridkot was suspended for allegedly tying granddaughter to gate amid heat.",
            "Delhi High Court directs police to remove unauthorized videos of Arvind Kejriwal's court hearing.",
            "Parliament's 3-day special session Live Updates.",
            "Three historic bills to implement 33 per cent women's quota in legislature, delimitation, and increase number of seats for Union Territories have been tabled in parliament."
        )

        val newsContent = arrayOf(
         getString(R.string.news_content), getString(R.string.news_content), getString(R.string.news_content), getString(R.string.news_content), getString(R.string.news_content)
        )

        // Set gesture of items inside Recycle View
        myRecyclerView.layoutManager = LinearLayoutManager(this)
        newsArrayList = arrayListOf<News>()

        for(index in newsImageArray.indices){
            val news = News(newsHeadingArray[index], newsImageArray[index], newsContent[index])
            newsArrayList.add(news)
        }

        var myAdapter = MyAdapter(newsArrayList, this)
        myRecyclerView.adapter = myAdapter

        myAdapter.setOnItemClickListener(object : MyAdapter.onItemClickListener{
            override fun onItemClick(position: Int) {
                //On clicking each item, action performed
                val intent = Intent(this@MainActivity, NewsDetailActivity::class.java)
                intent.putExtra("heading", newsArrayList[position].newsHeading)
                intent.putExtra("imageId", newsArrayList[position].newsImage)
                intent.putExtra("newsContent", newsArrayList[position].newsContent)
                startActivity(intent)
            }

        })
    }
}