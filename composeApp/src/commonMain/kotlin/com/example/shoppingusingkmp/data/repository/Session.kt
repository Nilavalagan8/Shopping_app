package com.example.shoppingusingkmp.data.repository

interface Session{
    fun setUserSession(email: String)
    fun getUserSession(): String?
    fun removeUserSession()
}