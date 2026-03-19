package com.example.shoppingusingkmp.data.local

import com.example.shoppingusingkmp.db.AppDatabase

class DataBaseFactory(
    driverFactory: DriverFactory
) {
    val database = AppDatabase(driverFactory.CreateDriver())
}