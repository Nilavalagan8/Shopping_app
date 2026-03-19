package com.example.shoppingusingkmp.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.shoppingusingkmp.data.model.BottomNavState
import com.example.shoppingusingkmp.data.model.Screens
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow

class BottomNavViewModel: ViewModel() {

    var selected by mutableStateOf<Screens>(Screens.Home)

    private val _navigationEvent  = Channel<BottomNavState>()
    val navigationEvent = _navigationEvent.receiveAsFlow()

    fun toHome(){
        _navigationEvent.trySend(BottomNavState.toHome)
        selected = Screens.Home
    }

    fun toCart(){
        _navigationEvent.trySend(BottomNavState.toCart)
        selected = Screens.Cart
    }

    fun toWishList(){
        _navigationEvent.trySend(BottomNavState.toWishList)
        selected = Screens.WishList
    }

    fun toOrderDetails(id: String){
        _navigationEvent.trySend(BottomNavState.toOrderdetails(id))
    }

    fun toProfile(){
        _navigationEvent.trySend(BottomNavState.toProfile)
        selected = Screens.Profile
    }

}