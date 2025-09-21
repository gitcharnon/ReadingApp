package com.charnonproject.readingapp

import android.app.Application
import com.charnonproject.readingapp.state.AppStateManager

class ReadingApp : Application() {
    lateinit var stateManager: AppStateManager
        private set

    override fun onCreate() {
        super.onCreate()
        stateManager = AppStateManager(this)
    }
}