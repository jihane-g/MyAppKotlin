package com.example.projetkotlin

import android.app.Application
import androidx.room.Room
import com.example.projetkotlin.databases.AppDatabase

class MyApp : Application() {
    companion object {
        lateinit var db: AppDatabase
            private set
    }

    override fun onCreate() {
        super.onCreate()
        db = Room.databaseBuilder(applicationContext, AppDatabase::class.java, "proj_db")
            .fallbackToDestructiveMigration()
            .build()
    }
}