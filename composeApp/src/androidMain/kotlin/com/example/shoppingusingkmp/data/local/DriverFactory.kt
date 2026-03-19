package com.example.shoppingusingkmp.data.local

import android.app.Application
import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.example.shoppingusingkmp.db.AppDatabase

actual class DriverFactory(
    private val context: Context
){
    actual fun CreateDriver(): SqlDriver{
        return AndroidSqliteDriver(
            schema = AppDatabase.Schema,
            context = context,
            name = "app.db"
        )
    }
}