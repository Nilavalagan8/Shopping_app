package com.example.shoppingusingkmp.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.shoppingusingkmp.data.repository.Session
import com.example.shoppingusingkmp.data.repository.UserRepository

class AuthViewModelFactory(
    private val userRepository: UserRepository,
    private val session: Session
): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        return AuthViewModel(userRepository,session) as T
    }
}