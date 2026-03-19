package com.example.shoppingusingkmp.data.model

data class Product(
    val id: String,
    val name: String,
    val description: String?,
    val price: Double,
    val imageUrl: String?,
    val stock: Long,
    val brand: String?,
    val rating: Double?
)