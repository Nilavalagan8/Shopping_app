package com.example.shoppingusingkmp.data.repository

import com.example.shoppingusingkmp.data.model.User
import com.example.shoppingusingkmp.db.AppDatabase

class UserRepository(
    database: AppDatabase
){
    private val queries = database.userQueries

 fun insertUser(email: String, name: String, passWord: String){
        queries.insertUser(email,name,passWord)
    }

   fun getUserByEmail(email: String): User?{
//        println("LoginLog repo-> "+queries.getUserByEmail(email).executeAsOneOrNull())
        return queries.getUserByEmail(email).executeAsOneOrNull()?.let {
            User(
                email = it.email,
                name = it.name,
                passWord = it.password
            )
        }
    }

    fun getAllUser(): List<User>{
        return queries.getAllUser() as List<User>
    }
}