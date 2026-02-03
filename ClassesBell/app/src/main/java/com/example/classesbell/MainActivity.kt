package com.example.classesbell

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.classesbell.ui.theme.ClassesBellTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import android.provider.Settings
import android.util.Log
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val sharedPref = getSharedPreferences("MyPrefs", MODE_PRIVATE)
        if(!sharedPref.contains("id"))
        {
            val editor = sharedPref.edit()
            editor.putInt("id", 0)
            editor.apply()
        }

        setContentView(R.layout.main_activity)
        findViewById<Button>(R.id.buttonTwo).setOnClickListener {
            val intent = Intent(this, handleAddition::class.java)
            startActivity(intent)

        }

        findViewById<Button>(R.id.buttonOne).setOnClickListener {
            val intent = Intent(this, setPerferences::class.java)
            startActivity(intent)

        }



    }
    @SuppressLint("SetTextI18n")
    override fun onStart() {
        super.onStart()
        val container = findViewById<LinearLayout>(R.id.cardContainer)
        val inflater = LayoutInflater.from(this)

        val db = AppDatabase.getDatabase(this)
        val dao = db.appDao()

        CoroutineScope(Dispatchers.IO).launch {
            val currentTime = System.currentTimeMillis()
            val subs: List<Subjects> = dao.getUpcomingSubjects(currentTime);
            val dates = mutableListOf<String>() ;
            var j:Int = 0;
            for (i in subs) {

                dates.add(dao.getDayById(i.DayId).Date)

            }
            val length = subs.size
            withContext(Dispatchers.Main) {
                if (length == 0) {
                    val textView = TextView(this@MainActivity).apply {
                        text = "You Do Not Have Any Class in future!"
                        textSize = 18f
                        setPadding(8, 8, 8, 8)
                    }
                    container.addView(textView)
                } else {
                    Log.d("salal", "Subjects found: ${subs.size}")
                    val recyclerView = findViewById<RecyclerView>(R.id.MainrecyclerView)
                    recyclerView.layoutManager = LinearLayoutManager(this@MainActivity)
                    val adapter = MainSubjectMyAdapter(subs, dates)
                    recyclerView.adapter = adapter;
                }
            }
        }
    }
}

fun formatTimeFromMillis(timeInMillis: Long): String {
    val format = SimpleDateFormat("h:mm a", Locale.getDefault())
    return format.format(Date(timeInMillis))
}

