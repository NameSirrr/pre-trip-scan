package com.example.driver.gate

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("pre-trip-scan", "engine ready=$ok ($message)") }
    }
}
