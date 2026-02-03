package com.example.classesbell

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import android.app.NotificationManager
import android.content.Intent
import android.provider.Settings


class setPerferences : AppCompatActivity() {

    private var isDND = false
    private var isSilent = false
    private var isVibrate = false
    private var durationMinutes = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.perferences_act)

        val prefs = getSharedPreferences("user_preferences", MODE_PRIVATE)
        val switchDND = findViewById<SwitchCompat>(R.id.switchDoNotDisturb)
        val switchSilent = findViewById<SwitchCompat>(R.id.switchSilent)
        val switchVibrate = findViewById<SwitchCompat>(R.id.switchVibrate)
        val minuteInput = findViewById<EditText>(R.id.minuteInput)
        val button = findViewById<Button>(R.id.button)
        val textView2 = findViewById<TextView>(R.id.textView2)

        // Load previous states
        isDND = prefs.getBoolean("dnd", false)
        isSilent = prefs.getBoolean("silent", false)
        isVibrate = prefs.getBoolean("vibrate", true)
        durationMinutes = prefs.getInt("duration_minutes", 5)
        textView2.text = "Notification Before: $durationMinutes minutes"


        // Apply to UI
        switchDND.isChecked = isDND
        switchSilent.isChecked = isSilent
        switchVibrate.isChecked = isVibrate
        minuteInput.setText(durationMinutes.toString())

        button.setOnClickListener {
            val a = minuteInput.text.toString().toInt()
            if(a >20)
            {
                Toast.makeText(this, "Only Max 20", Toast.LENGTH_SHORT).show()
            }
            else {
                prefs.edit().putInt("duration_minutes",a).apply()
                recreate()
            }

        }

        switchDND.setOnCheckedChangeListener { _, isChecked ->
            isDND = isChecked
            if(isChecked)
            {
                requestDndPermission(this)
            }
            prefs.edit().putBoolean("dnd", isChecked).apply()

        }

        switchSilent.setOnCheckedChangeListener { _, isChecked ->
            isSilent = isChecked
            prefs.edit().putBoolean("silent", isChecked).apply()
        }


        switchVibrate.setOnCheckedChangeListener { _, isChecked ->
            isVibrate = isChecked
            prefs.edit().putBoolean("vibrate", isChecked).apply()
        }


    }
    fun requestDndPermission(context: Context) {
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (!notificationManager.isNotificationPolicyAccessGranted) {
            val intent = Intent(Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS)
            context.startActivity(intent)
            Toast.makeText(context, "Please allow Do Not Disturb access for this app", Toast.LENGTH_LONG).show()
        }
    }
}
