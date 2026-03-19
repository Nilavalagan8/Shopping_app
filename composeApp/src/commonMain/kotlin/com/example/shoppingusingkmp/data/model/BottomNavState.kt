package com.example.shoppingusingkmp.data.model

sealed class BottomNavState{
    data object toHome: BottomNavState()
    data object toCart: BottomNavState()
    data object toProfile: BottomNavState()
    data object toWishList: BottomNavState()
    data class toOrderdetails(val id: String): BottomNavState()
}