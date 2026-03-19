package com.example.shoppingusingkmp.data.repository

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.example.shoppingusingkmp.data.model.Product
import com.example.shoppingusingkmp.db.AppDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ProductRepository(
    database: AppDatabase
) {
    val queries = database.productsQueries

    suspend fun getAllProduct(): Flow<List<Product>> {
        return queries.getAllProducts()
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { list ->
                list.map { product ->
                    Product(
                        id = product.id,
                        name = product.name,
                        description = product.description,
                        price = product.price,
                        imageUrl = product.imageUrl,
                        stock = product.stock,
                        brand = product.brand,
                        rating = product.rating
                    )
                }
            }
    }

    suspend fun getProductById(id: String): Product? {
        return queries.getProductbyId(id).executeAsOneOrNull()?.let {
            Product(
                id = it.id,
                name = it.name,
                description = it.description,
                price = it.price,
                imageUrl = it.imageUrl,
                stock = it.stock,
                brand = it.brand,
                rating = it.rating
            )
        }
    }

    suspend fun updateStock(stock: Long, id: String) {
        queries.updateStock(stock, id)
    }

    suspend fun increaseStock(stock: Long, id: String) {
        queries.increaseStock(stock, id)
    }

    suspend fun decreaseStock(stock: Long, id: String) {
        queries.decreaseStock(stock, id)
    }

    suspend fun insertProduct(
        id: String,
        name: String,
        description: String?,
        price: Double,
        imageUrl: String?,
        stock: Long,
        brand: String?,
        rating: Double?
    ) {
        queries.insertProduct(id, name, description, price, imageUrl, stock, brand, rating)
    }
    suspend fun isEmpty():Boolean{
        val count = queries.count().executeAsOne()
        println("LoginCount = $count")
        return count == 0L
    }

}