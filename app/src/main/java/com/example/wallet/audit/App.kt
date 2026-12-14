package com.example.wallet.audit

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("login-attempt-log", "engine ready=$ok ($message)") }
    }
}
