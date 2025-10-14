package com.example.rental.tuner

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("rental-lighting-tuner", "engine ready=$ok ($message)") }
    }
}
