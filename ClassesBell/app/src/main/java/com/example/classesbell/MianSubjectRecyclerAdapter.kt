package com.example.classesbell

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainSubjectMyAdapter(
    private val itemList: List<Subjects>,
    private val  Dates1:List<String>

) : RecyclerView.Adapter<MainSubjectViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MainSubjectViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.dashboadcardview, parent, false)
        return MainSubjectViewHolder(view)
    }

    override fun onBindViewHolder(holder: MainSubjectViewHolder, position: Int) {
        val item = itemList[position]

        // Set data to views
        holder.itemText.text = item.Subject
        holder.time.text ="${formatTimeFromMillis(item.StartTime)} - ${formatTimeFromMillis(item.endTime)}"
        holder.room.text = "Room: ${item.room}"
        holder.dates1.text = Dates1[position]
    }

    private fun formatTimeFromMillis(timeInMillis: Long): String {
        val format = SimpleDateFormat("h:mm a", Locale.getDefault())
        return format.format(Date(timeInMillis))
    }

    override fun getItemCount(): Int = itemList.size
}

class MainSubjectViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val itemText: TextView = itemView.findViewById(R.id.subject_name)
    val time: TextView = itemView.findViewById(R.id.subject_time)
    val room: TextView = itemView.findViewById(R.id.subject_room)
    val dates1 :TextView=itemView.findViewById(R.id.subject_date)
}
