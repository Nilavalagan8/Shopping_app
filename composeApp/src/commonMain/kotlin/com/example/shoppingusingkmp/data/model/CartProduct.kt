package com.example.shoppingusingkmp.data.model

data class CartProduct(
    val id: String,
    var name: String,
    var price: Double,
    var count: Long,
    val discription: String?,
    var isSelectedForPlaceOrder: Boolean = true
)