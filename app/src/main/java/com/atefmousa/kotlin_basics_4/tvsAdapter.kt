package com.atefmousa.kotlin_basics_4

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class tvsAdapter(val tvs_array: Array<tvsClass>) : RecyclerView.Adapter<tvsAdapter.ViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.tvs_design,parent,false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
       holder.bind(tvs_array[position])

    }

    override fun getItemCount(): Int {
       return tvs_array.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvs_image : ImageView = itemView.findViewById(R.id.tvImage)
        val tvs_price : TextView = itemView.findViewById(R.id.tvPrice)
        val tvs_name : TextView = itemView.findViewById(R.id.tvName)


        fun bind(tvs:tvsClass){
            tvs_price.text = tvs.price.toString()
            tvs_name.text = tvs.name
            tvs_image.setImageResource(tvs.image_id)


        }

    }


}