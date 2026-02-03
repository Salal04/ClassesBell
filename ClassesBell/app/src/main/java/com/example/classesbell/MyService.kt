package com.example.classesbell

import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.media.AudioManager
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.util.Log
import androidx.core.app.NotificationCompat

class ReminderService : Service() {
    private val SERVICE_CHANNEL_ID = "reminder_service_channel"
    private lateinit var notificationManager: NotificationManager
    private lateinit var audioManager: AudioManager
    private var originalRingerMode: Int = AudioManager.RINGER_MODE_NORMAL

    override fun onCreate() {
        super.onCreate()
        notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        audioManager = getSystemService(Context.AUDIO_SERVICE) as AudioManager
        createServiceNotificationChannel()
    }

    @SuppressLint("ForegroundServiceType")
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d("ReminderService", "onStartCommand called with intent: $intent")
        val i: Boolean = intent?.getBooleanExtra("notify",true)?:true
        if (i) {
            val title = intent?.getStringExtra("title") ?: "Reminder"
            val message = intent?.getStringExtra("message") ?: "It's time!"
            val triggerAt = intent?.getLongExtra("trigger_time", System.currentTimeMillis())
                ?: System.currentTimeMillis()
            val endTime = intent?.getLongExtra("end_time", triggerAt + 10000L) ?: triggerAt + 10000L

            val prefs = getSharedPreferences("user_preferences", Context.MODE_PRIVATE)
            val isDnd = prefs.getBoolean("dnd", false)
            val isSilent = prefs.getBoolean("silent", false)
            val vibrate = prefs.getBoolean("vibrate", true)
            val durationMin = prefs.getInt("duration_minutes", 0)

            val foregroundNotif = NotificationCompat.Builder(this, SERVICE_CHANNEL_ID)
                .setContentTitle("Reminder Service Active")
                .setContentText("Handling scheduled reminders...")
                .setSmallIcon(R.drawable.ic_launcher_foreground)
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .build()
            startForeground(1, foregroundNotif)

            val delay = triggerAt - System.currentTimeMillis()
            Handler(Looper.getMainLooper()).postDelayed({
                Log.d("ReminderService", "Triggering reminder: $title - $message")
                showReminderNotification(title, message)
                applySoundMode(isDnd, isSilent, vibrate, durationMin)
            }, if (delay > 0) delay else 0L)
        }

        return START_STICKY
    }

    private fun createServiceNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                SERVICE_CHANNEL_ID,
                "Reminder Service",
                NotificationManager.IMPORTANCE_LOW
            ).apply { description = "Channel for ReminderService foreground" }
            notificationManager.createNotificationChannel(channel)
        }
    }

    @SuppressLint("SuspiciousIndentation")
    private fun showReminderNotification(title: String, message: String) {
        val channelId = "ring_notifications"
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val importance = NotificationManager.IMPORTANCE_HIGH
            val description =  "Notifications with ringtone"
            val channel = NotificationChannel(channelId, channelId, importance).apply {
                this.description = description
                enableVibration(true)
            }
            notificationManager.createNotificationChannel(channel)
        }
        val builder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle(title)
            .setContentText(message)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            notificationManager.notify((System.currentTimeMillis() % 10000).toInt(), builder.build())
    }

    private fun applySoundMode(
        isDnd: Boolean,
        isSilent: Boolean,
        vibrate: Boolean,
        durationMin: Int
    ) {
        originalRingerMode = audioManager.ringerMode
        Log.d("ReminderService", "Original ringer mode: $originalRingerMode")
        val t = if (durationMin == 0) 10_000L else durationMin * 60_000L

        Handler(Looper.getMainLooper()).postDelayed({

            if(isDnd && Build.VERSION.SDK_INT >= Build.VERSION_CODES.M ) {
                    Log.d("ReminderService", "Enabling DND mode")
                    if (notificationManager.isNotificationPolicyAccessGranted) {
                        notificationManager.setInterruptionFilter(NotificationManager.INTERRUPTION_FILTER_NONE)
                    } else {
                        audioManager.ringerMode = AudioManager.RINGER_MODE_SILENT
                    }
                }
                else if(isSilent ) {
                    Log.d("ReminderService", "Setting RINGER_MODE_SILENT per isSilent")
                    audioManager.ringerMode = AudioManager.RINGER_MODE_SILENT
                }
                else if (vibrate) {
                    Log.d("ReminderService", "Setting RINGER_MODE_VIBRATE per vibrate")
                    audioManager.ringerMode = AudioManager.RINGER_MODE_VIBRATE
                }
                else  {
                    Log.d("ReminderService", "No specific mode, default to NORMAL")
                    audioManager.ringerMode = AudioManager.RINGER_MODE_NORMAL
                }
        }, t)
    }

    private fun restoreSoundMode(restoreDelay: Long) {
        Log.d("ReminderService", "Scheduling restore of ringer mode to $originalRingerMode after $restoreDelay ms")
        Handler(Looper.getMainLooper()).postDelayed({
            audioManager.ringerMode = originalRingerMode
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M &&
                notificationManager.isNotificationPolicyAccessGranted) {
                notificationManager.setInterruptionFilter(NotificationManager.INTERRUPTION_FILTER_ALL)
            }
            Log.d("ReminderService", "Ringer mode restored to $originalRingerMode")
        }, if (restoreDelay > 0) restoreDelay else 0L)
    }

    override fun onTaskRemoved(rootIntent: Intent?) {
        super.onTaskRemoved(rootIntent)
        Log.d("ReminderService", "Task removed, restarting service")
        val restartIntent = Intent(applicationContext, ReminderService::class.java)
        restartIntent.putExtras(rootIntent ?: Intent())
        restartIntent.putExtra("notify" , false);
        startService(restartIntent)
    }

    override fun onBind(intent: Intent?): IBinder? = null
}

