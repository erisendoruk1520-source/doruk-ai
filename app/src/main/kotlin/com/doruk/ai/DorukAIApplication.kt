package com.doruk.ai

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class DorukAIApplication : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}
