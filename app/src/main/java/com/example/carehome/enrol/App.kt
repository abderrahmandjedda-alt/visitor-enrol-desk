package com.example.carehome.enrol

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("visitor-enrol-desk", "engine ready=$ok ($message)") }
    }
}
