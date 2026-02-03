package com.example.classesbell
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MyAdapter(
    private val itemList:List<EnitiyDays>,
    private val onItemClick: (id:Int) -> Unit,
    private val onItemDelete: (item:EnitiyDays) -> Unit

) : RecyclerView.Adapter<MyViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.day_card_view, parent, false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val item = itemList[position]
        holder.itemText.text = item.Date
        holder.itemText2.text = item.dayName

        holder.button.setOnClickListener{
            onItemDelete(item)
        }

        holder.itemView.setOnClickListener {
            onItemClick(item.Id)
        }
    }

    override fun getItemCount(): Int {
        return itemList.size
    }
}

class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val itemText: TextView = itemView.findViewById(R.id.DaytextView2)
    val itemText2: TextView = itemView.findViewById(R.id.Daysubject_name)
    val button:Button = itemView.findViewById(R.id.button3)
}
