package com.example.shoppingusingkmp.viewModel

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateMap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoppingusingkmp.data.dataSource.ProductData
import com.example.shoppingusingkmp.data.model.CartProduct
import com.example.shoppingusingkmp.data.model.Product
import com.example.shoppingusingkmp.data.model.Screens
import com.example.shoppingusingkmp.data.repository.ProductRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import kotlin.let

class ShopViewModel(
    val productRepository: ProductRepository
) : ViewModel() {
    val data = ProductData()
    var cart = mutableStateMapOf<String, CartProduct>()
    var orders = mutableStateListOf<CartProduct>()
    val wishList = mutableStateMapOf<String, Product?>()
    var totalOrderPrice = mutableStateOf<Double>(0.0)

    var totalCartPrice = mutableStateOf<Double>(0.0)
    var totalSelectedCartPrice = mutableStateOf<Double>(0.0)
    var selectedItemCount = mutableStateOf<Int>(0)

    var selectedPaymentOption = mutableStateOf("COD")


    init {
        insertFakeDataIfNeeded()
        observeProducts()
    }

    var product = mutableStateListOf<Product>()


    fun loadData(){
        viewModelScope.launch(Dispatchers.IO) {
            val data = data.getProducts1()
            val lastId = product.lastOrNull()?.id?.toInt() ?: 0
            var inc: Int = 1
            data.forEach {
                productRepository.insertProduct(
                    (lastId.plus(inc)).toString(),
                    it.name,
                    it.description,
                    it.price,
                    it.imageUrl+"?w=300&h=300&fit=crop&auto=format&q=80",
                    it.stock,
                    it.brand,
                    it.rating
                )
                inc++
            }
        }
    }
    private fun insertFakeDataIfNeeded() {
        viewModelScope.launch(Dispatchers.IO) {

            if (productRepository.isEmpty()) {

                val data = data.getProducts()

                data.forEach {
                    productRepository.insertProduct(
                        it.id,
                        it.name,
                        it.description,
                        it.price,
                        it.imageUrl+"?w=300&h=300&fit=crop&auto=format&q=80",
                        it.stock,
                        it.brand,
                        it.rating
                    )
                }
            }
        }
    }
    private fun observeProducts() {
        viewModelScope.launch {
            productRepository.getAllProduct().collect { list ->
                product.clear()
                product.addAll(list)
            }
        }
    }


    fun addToCart(id: String){
        viewModelScope.launch {
            if (productRepository.getProductById(id)?.stock != null) {
                if (cart.containsKey(id)) {
                    countIncrease(id)
                    calculateCartTotal()
                    calculateSelectedCart()
                } else {
                    val cartData: CartProduct? = productRepository.getProductById(id)?.let {
                        CartProduct(
                            id = it.id,
                            name = it.name,
                            discription = it.description,
                            price = it.price,
                            count = 1
                        )
                    }
                    if (cartData != null) {
                        cart[id] = cartData
                        reduceProductStock(id)
                        calculateCartTotal()
                        calculateSelectedCart()
                    }
                }
            }
        }
    }

    fun countIncrease(id: String){
        viewModelScope.launch {
            cart[id]?.let {
                val product = productRepository.getProductById(id)
                if(product!=null && product.stock>0){
                    productRepository.decreaseStock(1,id)
                    cart[id] = it.copy(count = it.count + 1)
                }
            }
        }
    }

    fun reduceProductStock(id: String){
        viewModelScope.launch {
            productRepository.decreaseStock(1,id)
        }
    }

    fun countdecrease(id: String){
        viewModelScope.launch {
            val cartItem = cart[id] ?: return@launch
            if (cartItem.count > 1) {
                productRepository.increaseStock(1, id)
                cart[id] = cartItem.copy(count = cartItem.count - 1)
            } else {
                productRepository.increaseStock(1, id)
                cart.remove(id)
            }
            calculateCartTotal()
            calculateSelectedCart()
        }
    }

    fun removeTOCart(id: String){
        cart.remove(id)
        calculateCartTotal()
    }

    fun removeTOWishList(id: String){
        wishList.remove(id)
    }
    fun updateStock(id: String,cnt: Long){
        viewModelScope.launch {
            productRepository.updateStock(cnt, id)
        }
    }

    fun addToOrders(){
        val selectedItems = cart.filterValues { it.isSelectedForPlaceOrder }

        for (item in selectedItems){
            orders.add(item.value)
            cart.remove(item.key)
        }
        calculateSelectedCart()
        calculateCartTotal()
        calculateOrderTotal()
    }

    fun calculateSelectedCart(){
        var tot = 0.0
        val selectedItems = cart.filterValues { it.isSelectedForPlaceOrder }
        for(values in selectedItems){

            values.value.price.times(values.value.count).let { tot+= (it) }
        }
        totalSelectedCartPrice.value = tot
    }

    fun checkBoxCart(id: String){
        cart[id]?.let {
            cart[id] = it.copy(isSelectedForPlaceOrder = !it.isSelectedForPlaceOrder)
            selectedItemCount.value++
        }
        calculateSelectedCart()
    }

    fun calculateOrderTotal (){
        var tot = 0.0
        for(values in orders){

            values.price.times(values.count).let { tot += (it) }
        }
        totalOrderPrice.value = tot
    }
    fun calculateCartTotal (){
        var tot = 0.0
        for(values in cart.values){

            values.price.times(values.count).let { tot+= (it) }
        }
        totalCartPrice.value = tot
    }

    fun addToWishList(id: String){
        viewModelScope.launch {
            val product = productRepository.getProductById(id)
            if (!wishList.containsKey(id)) {
                wishList[id] = product
            }
        }
    }

    fun getProduct(id: String, onResult: (Product?)-> Unit){
        viewModelScope.launch {
            onResult(productRepository.getProductById(id))
        }
    }

}