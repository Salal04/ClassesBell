package com.example.classesbell

import android.app.DatePickerDialog
import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.navigation.fragment.findNavController
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.Calendar


class addDay : Fragment() {

    private var b1: Button? = null
    private var editTextDate: EditText? = null
    private var editTextDayName: EditText? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_add_day, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        editTextDate = view.findViewById(R.id.editTextDate)
        editTextDayName = view.findViewById(R.id.editTextDayName)
        b1 = view.findViewById(R.id.btnSubmitDay)

        // DatePicker logic
        editTextDate?.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(
                requireContext(),
                { _, selectedYear, selectedMonth, selectedDay ->
                    val selectedDate = "$selectedDay/${selectedMonth + 1}/$selectedYear"
                    editTextDate?.setText(selectedDate)
                },
                year, month, day
            )
            datePickerDialog.show()
        }

        // Submit button logic
        b1?.setOnClickListener {
            val sharedPref = requireContext().getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)
            val id = sharedPref.getInt("id", -1)
            val date = editTextDate?.text.toString()
            val name = editTextDayName?.text.toString()

            CoroutineScope(Dispatchers.IO).launch {
                val db = AppDatabase.getDatabase(requireContext())
                db.appDao().insertDay(EnitiyDays(id, date, name))
                sharedPref.edit().putInt("id", id + 1).apply()
            }

            val bundle = Bundle().apply {
                putInt("id", id)
            }
            findNavController().navigate(R.id.action_addDay_to_addSubject, bundle)
        }
    }
}
