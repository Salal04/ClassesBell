package com.example.classesbell

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class SubjectList : Fragment() {
    // TODO: Rename and change types of parameters
    private var par: Int = 1


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("salal", "onCreate called")
        arguments?.let {
            par = it.getInt("id")
            Log.d("salal", "id: $par")
        }





    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_subject_list, container, false)
    }

    fun canScheduleAlarm(context: Context): Boolean {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            alarmManager.canScheduleExactAlarms()
        } else {
            true
        }
    }

//    fun cancelReminder(context: Context, scheduleTime: Long) {
//        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
//
//        val intent = Intent(context, ReminderReceiver::class.java)
//        val pendingIntent = PendingIntent.getBroadcast(
//            context,
//            scheduleTime.toInt(),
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
            val subs: List<Subjects> = dao.getSubjectsForDay(par)

            withContext(Dispatchers.Main) {
                val emptyTextView = view.findViewById<TextView>(R.id.emptyText)

                if (subs.isEmpty()) {
                    emptyTextView.visibility = View.VISIBLE
                } else {
                    emptyTextView.visibility = View.GONE
                    Log.d("SubjectList", "Subjects found: ${subs[0].Subject}")

                    val recyclerView = view.findViewById<RecyclerView>(R.id.SubrecyclerView)
                    recyclerView.layoutManager = LinearLayoutManager(requireContext())
                    val adapter = SubjectMyAdapter(subs) { clickedItem ->
                        CoroutineScope(Dispatchers.IO).launch {
                            Log.d("salal", "actual called!")
                            //cancelReminder(requireContext(), clickedItem.StartTime)
                            dao.deleteSubject(clickedItem)
                        }
                    }
                    recyclerView.adapter = adapter
                }
            }

        }

        view.findViewById<FloatingActionButton>(R.id.Subfab_add).setOnClickListener {
            val bundle = Bundle().apply {
                putInt("id", par)
            }
            findNavController().navigate(R.id.action_subjectList_to_addSubject ,bundle )
        }
    }


}