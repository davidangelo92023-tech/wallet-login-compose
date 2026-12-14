package com.example.wallet.compose

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("wallet-login-compose", "engine ready=$ok ($message)") }
    }
}
