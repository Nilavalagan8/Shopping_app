package com.example.shoppingusingkmp.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.ShoppingCartCheckout
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.layout
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.shoppingusingkmp.data.model.CartProduct
import com.example.shoppingusingkmp.data.model.Product
import com.example.shoppingusingkmp.data.model.Screens
import com.example.shoppingusingkmp.functions.AlertDialog
import com.example.shoppingusingkmp.functions.QuantityControl
import com.example.shoppingusingkmp.viewModel.BottomNavViewModel
import com.example.shoppingusingkmp.viewModel.ShopViewModel
import kotlin.collections.containsKey


@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun  Cart(shopViewModel: ShopViewModel,bottomNavViewModel: BottomNavViewModel,navController: NavController){

    var selectedProduct by remember { mutableStateOf<CartProduct?>(null) }
    val sheetState = rememberModalBottomSheetState()
    var showAlertDialog by remember { mutableStateOf(false) }
    if(showAlertDialog){
        AlertDialog("Order","Order Confirmation ",bottomNavViewModel,navController,{showAlertDialog = false})
    }
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            if (shopViewModel.cart.entries.toList().isNotEmpty()) {
                LazyColumn(
                    modifier = Modifier.height(600.dp)
                ) {

                    items(shopViewModel.cart.entries.toList()) { entry ->

                        val product = entry.value
                        val id = entry.key

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                                .clickable(
                                    onClick = {
                                        selectedProduct = product
                                    }
                                ),
                            elevation = CardDefaults.cardElevation(4.dp)
                        ) {

                            Row(
                                modifier = Modifier
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = product.isSelectedForPlaceOrder,
                                    onCheckedChange = {
                                        shopViewModel.checkBoxCart(id)
                                    }
                                )
                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {

                                    Text(
                                        text = product.name,
                                        style = MaterialTheme.typography.titleMedium
                                    )

                                    Spacer(modifier = Modifier.height(4.dp))

                                    Text(
                                        text = product.discription.toString(),
                                        style = MaterialTheme.typography.bodySmall,
                                    )
                                }
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    QuantityControl(shopViewModel, id)
                                    Text(
                                        text = "Total Amount : "+(product.price * product.count).toString()
                                    )
                                }
                            }
                        }
                    }
                }
            } else {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.AddShoppingCart,
                        contentDescription = null
                    )
                    Text(
                        text = "Cart is Empty ",
                        fontSize = 30.sp
                    )
                }
            }
        }
        if(shopViewModel.cart.entries.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp).align(Alignment.BottomCenter),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val total = shopViewModel.totalCartPrice.value
                    Text("Total Amount :")
                    Text("$total")
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Total Selected Amount :")
                    Text(shopViewModel.totalSelectedCartPrice.value.toString())
                    Button(
                        onClick = {
                            showAlertDialog = true
                        },
                        enabled = shopViewModel.totalSelectedCartPrice.value > 0
                    ) {
                        Text("Place Orders")
                    }
                }
            }
        }

            selectedProduct?.let { product ->
                ModalBottomSheet(
                    onDismissRequest = { selectedProduct = null },
                    sheetState = sheetState
                ) {
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(10.dp)
                    ) {
                        Card (
                        ) {
                            AsyncImage(
                                model = shopViewModel.product.find { it.id == product.id }?.imageUrl,
                                contentDescription = null,
                                modifier = Modifier.fillMaxWidth().height(300.dp),
                                contentScale = ContentScale.Crop
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(12.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Text(
                                    text = product.name,
                                    style = MaterialTheme.typography.titleMedium
                                )
                                IconButton(
                                    onClick = {
                                        if (!shopViewModel.wishList.containsKey(product.id))
                                            shopViewModel.addToWishList(product.id)
                                        else
                                            shopViewModel.removeTOWishList(product.id)
                                    }
                                ) {
                                    Icon(
                                        imageVector =
                                            if (shopViewModel.wishList.containsKey(product.id))
                                                Icons.Default.Favorite
                                            else
                                                Icons.Default.FavoriteBorder,
                                        contentDescription = null,
                                        tint = if (shopViewModel.wishList.containsKey(product.id)) Color.Red
                                        else Color.Gray
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(15.dp))

                            Text(
                                text = shopViewModel.product.find { it.id==product.id }?.brand?:"",
                                style = MaterialTheme.typography.displayMedium
                            )

                            Spacer(modifier = Modifier.height(15.dp))

                            Text(
                                text = shopViewModel.product.find { it.id == product.id }?.description?:"",

                                )

                            Spacer(modifier = Modifier.height(15.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.Bottom,
                                horizontalArrangement = Arrangement.End
                            ) {
                                Text(
                                    text = shopViewModel.product.find { it.id == product.id }?.stock.toString()+" Items Available",
                                    style = MaterialTheme.typography.titleSmallEmphasized
                                )
                            }

                            Spacer(modifier = Modifier.height(15.dp))

                            Text(
                                text = "$ "+shopViewModel.product.find { it.id == product.id }?.price.toString(),
                                style = MaterialTheme.typography.displayMediumEmphasized
                            )

                            Spacer(modifier = Modifier.height(30.dp))

                            val tot = (shopViewModel.cart[product.id]?.price ?: product.price ) * (shopViewModel.cart[product.id]?.count ?: product.count)
                            Text("Total Amount : $tot")
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "quantity : ${shopViewModel.cart[product.id]?.count}"
                                )
                                Row {
                                    if (!shopViewModel.cart.containsKey(product.id)) {
                                        Button(
                                            onClick = {
                                                shopViewModel.addToCart(product.id)
                                            },
                                        ) {
                                            Text(
                                                "Cart"
                                            )
                                        }
                                        selectedProduct = null
                                    } else {
                                        val cartItem = shopViewModel.cart[product.id]
                                        if (cartItem != null)
                                            QuantityControl(shopViewModel, product.id)
                                    }
                                }
                            }
                            Card(
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth()
                                        .background(Color.White)
                                        .clickable(
                                            onClick = {
                                                navController.navigate(Screens.WishList.screen)
                                            }
                                        ).padding(vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center,

                                    ) {
                                    Text("Go To WishList")
                                }
                            }
                        }
                    }
                }
            }

    }
}