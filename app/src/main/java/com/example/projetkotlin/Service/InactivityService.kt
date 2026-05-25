package com.example.projetkotlin.Service

import android.app.Service
import android.content.Intent
import android.os.Handler
import android.os.IBinder
import android.widget.Toast
import com.example.projetkotlin.MainActivity


class InactivityService : Service() {

    private val handler = Handler()
    private val logoutRunnable = Runnable {
        Toast.makeText(this, "Vous avez été déconnecté(e) pour inactivité", Toast.LENGTH_SHORT).show()
        val intent = Intent(this, MainActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
        startActivity(intent)
        stopSelf()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        handler.postDelayed(logoutRunnable, 60 * 1000)
        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacks(logoutRunnable)
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }
}
