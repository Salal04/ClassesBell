package com.example.classesbell

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class DaysList : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_days_list, container, false)
    }

//    fun cancelReminder(context: Context, scheduleTime: Long) {
//        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
//
//        val intent = Intent(context, ReminderReceiver::class.java)
//        val pendingIntent = PendingIntent.getBroadcast(
//            context,
//            scheduleTime.toInt(), // same request code used in schedule
//            intent,
//            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
//        )
//
//        alarmManager.cancel(pendingIntent)
//    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val db = AppDatabase.getDatabase(requireContext())
        val dao = db.appDao()

        CoroutineScope(Dispatchers.IO).launch {
            val subs: List<EnitiyDays> = dao.getAllDays()
            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            val today = sdf.parse(sdf.format(Date()))!!

            val pastDays = subs.filter { sdf.parse(it.Date)?.before(today) == true }
            val todayDays = subs.filter { sdf.parse(it.Date)?.equals(today) == true }
            val futureDays = subs.filter { sdf.parse(it.Date)?.after(today) == true }


            withContext(Dispatchers.Main) {
                val recyclerView1 = view.findViewById<RecyclerView>(R.id.recyclerToday)
                recyclerView1.layoutManager = LinearLayoutManager(requireContext())
                val adapter1 = getAdpter(todayDays , dao)
                recyclerView1.adapter = adapter1

                val recyclerView2 = view.findViewById<RecyclerView>(R.id.recyclerPast)
                recyclerView2.layoutManager = LinearLayoutManager(requireContext())
                val adapter2 = getAdpter(pastDays , dao)
                recyclerView2.adapter = adapter2

                val recyclerView3 = view.findViewById<RecyclerView>(R.id.recyclerFuture)
                recyclerView3.layoutManager = LinearLayoutManager(requireContext())
                val adapter3 = getAdpter(futureDays , dao)
                recyclerView3.adapter = adapter3

            }
        }
        view.findViewById<FloatingActionButton>(R.id.fab_add).setOnClickListener {
            findNavController().navigate(R.id.action_daysList_to_addDay)
        }
    }

    fun getAdpter(subs:List<EnitiyDays> , dao: AppDao):MyAdapter
    {
        val adapter = MyAdapter(
            subs,
            onItemClick = { id ->
                val bundle = Bundle().apply {
                    putInt("id", id)
                }
                findNavController().navigate(R.id.action_daysList_to_subjectList, bundle)
            },
            onItemDelete = { item ->
                CoroutineScope(Dispatchers.IO).launch {
                    val a = dao.getSubjectsForDay(item.Id)
//                    for (i in a) {
//                        cancelReminder(requireContext(), i.StartTime)
//                    }
                    dao.deleteDay(item)
                }
                //restart the activity
                findNavController().run {
                    val currentId = currentDestination?.id
                    currentId?.let {
                        popBackStack(it, true)
                        navigate(it)
                    }
                }

            }
        )
        return adapter
    }
}
