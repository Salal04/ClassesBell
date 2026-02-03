package com.example.classesbell

import android.app.TimePickerDialog
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TimePicker
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class addSubject : Fragment() {

    private var startTimeEditText: EditText? = null
    private var endTimeEditText: EditText? = null
    private var subjectEditText: EditText? = null
    private var roomEditText: EditText? = null
    private var ringCheckbox: CheckBox? = null
    private var submitButton: Button? = null

    private var dayId: Int = 1
    private var dateYear: Int = 2025
    private var dateDay: Int = 1
    private var dateMonth: Int = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            dayId = it.getInt("id", dayId)
        }
        CoroutineScope(Dispatchers.IO).launch {
            val days1 = AppDatabase.getDatabase(requireContext()).appDao().getDayById(dayId)
            val parts = days1.Date.split("/")
            dateDay = parts[0].toInt()
            dateMonth = parts[1].toInt() - 1
            dateYear = parts[2].toInt()
        }
    }

    override fun onCreateView(
        inflater: android.view.LayoutInflater,
        container: android.view.ViewGroup?,
        savedInstanceState: Bundle?
    ) = inflater.inflate(R.layout.fragment_add_subject, container, false)

    override fun onViewCreated(view: android.view.View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        startTimeEditText = view.findViewById(R.id.startTime)
        endTimeEditText = view.findViewById(R.id.endTime)
        subjectEditText = view.findViewById(R.id.Subject)
        roomEditText = view.findViewById(R.id.room)
        ringCheckbox = view.findViewById(R.id.checkbox1)
        submitButton = view.findViewById(R.id.btnSubmitSubj)

        // Time picker for Start Time
        startTimeEditText?.setOnClickListener {
            val cal = Calendar.getInstance()
            TimePickerDialog(requireContext(), { _: TimePicker, hour: Int, minute: Int ->
                val selCal = Calendar.getInstance().apply {
                    set(Calendar.HOUR_OF_DAY, hour)
                    set(Calendar.MINUTE, minute)
                }
                val fmt = SimpleDateFormat("h:mm a", Locale.getDefault())
                startTimeEditText?.setText(fmt.format(selCal.time))
            }, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), false).show()
        }

        // Time picker for End Time
        endTimeEditText?.setOnClickListener {
            val cal = Calendar.getInstance()
            TimePickerDialog(requireContext(), { _: TimePicker, hour: Int, minute: Int ->
                val selCal = Calendar.getInstance().apply {
                    set(Calendar.HOUR_OF_DAY, hour)
                    set(Calendar.MINUTE, minute)
                }
                val fmt = SimpleDateFormat("h:mm a", Locale.getDefault())
                endTimeEditText?.setText(fmt.format(selCal.time))
            }, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), false).show()
        }

        submitButton?.setOnClickListener {
            val sub = getSubjectFromInput() ?: return@setOnClickListener
            val prefs = requireContext().getSharedPreferences("user_preferences", Context.MODE_PRIVATE)
            val min = prefs.getInt("duration_minutes", 0)
            var alarmTime = sub.StartTime - min * 60 * 1000
            if (alarmTime <= 0) alarmTime = System.currentTimeMillis() + 10000 // fallback

            CoroutineScope(Dispatchers.IO).launch {
                AppDatabase.getDatabase(requireContext()).appDao().insertSubject(sub)
            }

            // Start foreground service
            val serviceIntent = Intent(requireContext(), ReminderService::class.java).apply {
                putExtra("title", sub.Subject)
                putExtra("message", "Class of ${sub.Subject} start in room ${sub.room}")
                putExtra("duration_minutes", min)
                putExtra("trigger_time", alarmTime)
                putExtra("end_time", alarmTime + (sub.endTime - sub.StartTime))
            }
            ContextCompat.startForegroundService(requireContext(), serviceIntent)

            startActivity(Intent(requireContext(), MainActivity::class.java))
        }
    }

    private fun getSubjectFromInput(): Subjects? {
        val name = subjectEditText?.text.toString().trim()
        val room = roomEditText?.text.toString().trim()
        val startStr = startTimeEditText?.text.toString().trim()
        val endStr = endTimeEditText?.text.toString().trim()
        if (name.isBlank() || startStr.isBlank() || endStr.isBlank()) {
            Toast.makeText(context, "Please fill all required fields", Toast.LENGTH_SHORT).show()
            return null
        }
        val startMs = TimeBusinessLogic.getScheduleMillis(dateYear, dateMonth, dateDay, startStr)
        val endMs = TimeBusinessLogic.getScheduleMillis(dateYear, dateMonth, dateDay, endStr)
        if (startMs == null || endMs == null || endMs <= startMs) {
            Toast.makeText(context, "Invalid time selection", Toast.LENGTH_SHORT).show()
            return null
        }
        return Subjects(
            Id = 0,
            DayId = dayId,
            Subject = name,
            room = room,
            StartTime = startMs,
            endTime = endMs,
            ring = ringCheckbox?.isChecked ?: false
        )
    }
}
