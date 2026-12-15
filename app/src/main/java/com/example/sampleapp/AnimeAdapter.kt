package com.example.sampleapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class AnimeAdapter(private val onClick: (Anime) -> Unit) :
    RecyclerView.Adapter<AnimeAdapter.ViewHolder>() {

    private var items: List<Anime> = emptyList()

    fun submitList(list: List<Anime>) {
        items = list
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_anime, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val anime = items[position]
        holder.title.text = anime.title
        Glide.with(holder.itemView.context)
            .load(anime.cover)
            .into(holder.cover)
        holder.itemView.setOnClickListener { onClick(anime) }
    }

    override fun getItemCount(): Int = items.size

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.textTitle)
        val cover: ImageView = view.findViewById(R.id.imageCover)
    }
    }
