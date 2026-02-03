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

class SubjectMyAdapter(
    private val itemList: List<Subjects>,
    private val onDeleteItem: (Subjects) -> Unit,

) : RecyclerView.Adapter<SubjectViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SubjectViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.cardview, parent, false)
        return SubjectViewHolder(view)
    }

    override fun onBindViewHolder(holder: SubjectViewHolder, position: Int) {
        val item = itemList[position]

        // Set data to views
        holder.itemText.text = item.Subject
        holder.time.text ="${formatTimeFromMillis(item.StartTime)} - ${formatTimeFromMillis(item.endTime)}"
        holder.room.text = "Room: ${item.room}"

        holder.del.setOnClickListener {
            Log.d("salal" , "AddapterDel Called!")
            onDeleteItem(item)
        }
    }

    private fun formatTimeFromMillis(timeInMillis: Long): String {
        val format = SimpleDateFormat("h:mm a", Locale.getDefault())
        return format.format(Date(timeInMillis))
    }

    override fun getItemCount(): Int = itemList.size
}

class SubjectViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val itemText: TextView = itemView.findViewById(R.id.subject_name)
    val time: TextView = itemView.findViewById(R.id.subject_time)
    val room: TextView = itemView.findViewById(R.id.subject_room)
    val del: Button = itemView.findViewById(R.id.button4)
}
