package com.example.shoppingusingkmp.viewModel

import androidx.compose.animation.core.AnimationState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import com.example.shoppingusingkmp.data.model.AuthNavState
import com.example.shoppingusingkmp.data.model.User
import com.example.shoppingusingkmp.data.repository.UserRepository
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel
import com.example.shoppingusingkmp.data.repository.Session

class AuthViewModel(
    private val userRepository: UserRepository,
    private val session : Session
): ViewModel(){




    val authNavState = mutableStateOf<AuthNavState>(AuthNavState.toLogin)
    val toast = mutableStateOf<String?>(null)

    var email by mutableStateOf("")
    var userName by mutableStateOf("")
    var passWord by mutableStateOf("")

    val selectedImageUri =  mutableStateOf<String?>(null)
//        private set

    init {
//        println("LoginLog----")
        if(isLoggedIn()){
//            println("LoginLog -- in true")
            authNavState.value = AuthNavState.toMain
        }
    }

    fun setImage(Uri: String){
        selectedImageUri.value = Uri
    }



    fun clearFormVariables(){
        email = ""
        userName = ""
        passWord = ""
    }

    private fun getUser(email: String): User?{
        return userRepository.getUserByEmail(email)
    }

    private fun setLoggedUser(id: String){
        session.setUserSession(id)
    }

    fun register(){
        if(userName.isNotBlank() && email.isNotBlank() && passWord.isNotBlank()){
            if(validateEmail(email)) {
                if (getUser(email) == null) {
                    println("Register Log-"+userRepository.insertUser(email,userName,passWord).toString())
                    toast.value = "Success"
                    clearFormVariables()
                    setLoggedUser(email)
                    authNavState.value = AuthNavState.toMain
                } else {
                    toast.value = "Email Already Exist Try a New Email"
                }
            }
            else{
                toast.value = "Enter valid Email "
            }
        }
        else{
            toast.value = "Invalid data"
        }
    }

    fun login(){
        if(email.isNotBlank() && validateEmail(email) && passWord.isNotBlank()) {
            val user = getUser(email)
//            println("LoginLog - "+user.toString())
            if (user != null) {
                if (user.passWord == passWord) {
                    setLoggedUser(email)
                    clearFormVariables()
                    toast.value = "Success"
                    authNavState.value = AuthNavState.toMain
                } else {
                    toast.value = "Incorrect Password"
                }
            } else {
                toast.value = "user Not SignUp First"
            }
        }
        else{
            toast.value = "Enter Valid Details"
        }
    }


    fun isLoggedIn(): Boolean{
        println("LoginLog--- 1")
        val check = session.getUserSession() !=null
//        println("LoginLog---2"+check+"  "+session.getUserSession())
        return check
    }

    fun loggOut(){
        session.removeUserSession()
        authNavState.value = AuthNavState.toLogin
    }

    fun clearToast(){
        toast.value = null
    }

    fun toLogin(){
        clearFormVariables()
        authNavState.value = AuthNavState.toLogin
    }

    fun toSignUp(){
        clearFormVariables()
        authNavState.value = AuthNavState.toSignUp
    }

    fun navigated(){
        authNavState.value = AuthNavState.Idle
    }

    private fun validateEmail(email: String): Boolean{
        val regex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
        return regex.matches(email)
    }

    fun logCheck(){
        println("Login *****")
    }

}