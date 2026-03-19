package com.example.shoppingusingkmp.functions

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavController
import com.example.shoppingusingkmp.data.model.AuthNavState
import com.example.shoppingusingkmp.data.model.Screens

fun authNav(
    state: AuthNavState,
    navController: NavController,
){
    when(state){
        AuthNavState.toLogin -> {
            navController.navigate(Screens.Login.screen) {
                popUpTo(Screens.Main.screen) { inclusive = true }
            }
        }

        AuthNavState.toMain -> {
            navController.navigate(Screens.Main.screen) {
                popUpTo(Screens.Login.screen) { inclusive = true }
            }
        }

        AuthNavState.toSignUp -> {
            navController.navigate(Screens.SignUp.screen)
        }


        else -> Unit
    }
}

fun authToast(
    toastVal: String?,
    context: Context,
    clearToast: ()-> Unit
){
    toastVal?.let{
        Toast.makeText(context,it, Toast.LENGTH_SHORT).show()
        clearToast()
    }
}