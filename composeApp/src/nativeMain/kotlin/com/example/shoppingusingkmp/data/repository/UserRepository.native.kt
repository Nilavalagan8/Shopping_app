package com.example.shoppingusingkmp.data.repository

actual class UserRepository actual constructor() {
    actual fun getUser(): MutableMap<String, com.example.shoppingusingkmp.data.model.User> {
        TODO("Not yet implemented")
    }

    actual fun saveUser(users: MutableMap<String, com.example.shoppingusingkmp.data.model.User>) {
    }

    actual fun setLoggedUser(id: String) {
    }

    actual fun getLoggedUser(): String? {
        TODO("Not yet implemented")
    }

    actual fun removeLoggedUser() {
    }
}