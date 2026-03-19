package com.example.shoppingusingkmp

import android.content.Context
import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.shoppingusingkmp.data.local.DataBaseFactory
import com.example.shoppingusingkmp.data.local.DriverFactory
import com.example.shoppingusingkmp.data.model.AuthNavState
import com.example.shoppingusingkmp.data.model.Screens
import com.example.shoppingusingkmp.data.repository.ProductRepository
import com.example.shoppingusingkmp.data.repository.Session
import com.example.shoppingusingkmp.data.repository.SessionManage
import com.example.shoppingusingkmp.data.repository.UserRepository
import com.example.shoppingusingkmp.functions.authNav
import com.example.shoppingusingkmp.functions.authToast
import com.example.shoppingusingkmp.view.Login
import com.example.shoppingusingkmp.view.MyScreen
import com.example.shoppingusingkmp.view.SignUp
import com.example.shoppingusingkmp.viewModel.BottomNavViewModel
import com.example.shoppingusingkmp.viewModel.ShopViewModel
import com.example.shoppingusingkmp.viewModel.AuthViewModel
import com.example.shoppingusingkmp.viewModel.AuthViewModelFactory
import com.example.shoppingusingkmp.viewModel.ShopViewModelFactory

@Composable
fun App(
){


    val context = LocalContext.current
    val appContext = context.applicationContext
    val navigationController = rememberNavController()



    val database = DataBaseFactory(DriverFactory(appContext)).database
    val userRepository = UserRepository(database)
    val session = SessionManage(appContext)
    val productRepository = ProductRepository(database)

    val viewModel = viewModel<AuthViewModel>(
        factory = AuthViewModelFactory(userRepository, session)
    )

    LaunchedEffect(viewModel.authNavState.value) {
        val state = viewModel.authNavState.value

        if (state != AuthNavState.Idle) {
            authNav(state, navigationController)
            viewModel.navigated()
        }
    }
    val shopViewModel = viewModel<ShopViewModel>(
        factory = ShopViewModelFactory(productRepository)
    )
    val bottomNavViewModel: BottomNavViewModel = viewModel()

    LaunchedEffect(viewModel.toast.value) {
        authToast(viewModel.toast.value, context) {
            viewModel.clearToast()
        }
    }




    NavHost(navigationController, startDestination = Screens.Login.screen){
        composable(Screens.Login.screen){
            Login(viewModel)
        }
//        Log.d("Login","LoginApp")
        composable(Screens.SignUp.screen){
          SignUp(viewModel)
        }
        composable(Screens.Main.screen){
//            Log.d("Login","LoginApp")
            MyScreen(viewModel,bottomNavViewModel,shopViewModel)
        }
    }
}