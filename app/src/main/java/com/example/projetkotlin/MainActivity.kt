package com.example.projetkotlin

import android.Manifest
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.app.ActivityCompat
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.example.projetkotlin.Navigation.AppNavHost
import com.example.projetkotlin.Notification.NotificationHelper
import com.example.projetkotlin.Service.InactivityService
import com.example.projetkotlin.ui.theme.ProjetKotlinTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        NotificationHelper.createNotificationChannel(this)
        enableEdgeToEdge()
        val intent = Intent(this, InactivityService::class.java)
        startService(intent)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                1
            )
        }

        enableEdgeToEdge()
        setContent {
            ProjetKotlinTheme {
                AppNavHost()
            }
        }
    }
    override fun onUserInteraction() {
        super.onUserInteraction()

        val resetIntent = Intent("RESET_INACTIVITY")
        LocalBroadcastManager.getInstance(this).sendBroadcast(resetIntent)
    }
}