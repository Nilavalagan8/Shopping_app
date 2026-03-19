package com.example.shoppingusingkmp.data.local

import app.cash.sqldelight.db.SqlDriver

expect class DriverFactory{
    fun CreateDriver(): SqlDriver
}