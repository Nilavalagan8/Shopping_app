package com.example.shoppingusingkmp.data.model

sealed class Screens(val screen: String){
    data object Home: Screens("home")
    data object Cart: Screens("cart")
    data object WishList: Screens("wishlist")
    data object Profile: Screens("profile")
    data object Orders: Screens("orders")
    data object Login: Screens("login")
    data object SignUp: Screens("signup")
    data object Main: Screens("main")
    data object ProuctDetail: Screens("productMain")
    data object OrderDetail: Screens("order_details")

    data object Payments: Screens("payment")
}
