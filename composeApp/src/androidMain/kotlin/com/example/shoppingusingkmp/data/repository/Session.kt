package com.example.shoppingusingkmp.data.repository

import android.content.Context
import com.google.gson.Gson
import androidx.core.content.edit

class SessionManage(
    private val context: Context
): Session{
    private val pref = context.getSharedPreferences("Session", Context.MODE_PRIVATE)

    override fun setUserSession(email: String){
        pref.edit { putString("user_email", email) }
    }

    override fun getUserSession(): String?{
        println("Login log5"+pref.getString("user_email",null))
        return pref.getString("user_email",null)
    }
    override fun removeUserSession(){
        pref.edit { remove("user_email") }
    }
}