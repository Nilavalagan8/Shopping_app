package com.example.shoppingusingkmp.view

import android.content.Context
import androidx.browser.customtabs.CustomTabsIntent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.shoppingusingkmp.data.model.Screens
import com.example.shoppingusingkmp.functions.QuantityControl
import com.example.shoppingusingkmp.viewModel.BottomNavViewModel
import com.example.shoppingusingkmp.viewModel.ShopViewModel
import java.net.URLEncoder

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ProductDetailScreen(id: String?,shopViewModel: ShopViewModel, navController: NavController,bottomNavViewModel: BottomNavViewModel){
    val context = LocalContext.current
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Product Details") },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(
                            Icons.Default.ArrowBackIosNew,
                            null
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
//                            bottomNavViewModel.toWishList()
                            navController.navigate(Screens.WishList.screen)
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp),
                            tint = Color.Gray
                        )
                    }

                        IconButton(
                            onClick = {
//                                bottomNavViewModel.toCart()
                                navController.navigate(Screens.Cart.screen)
                            },
                            modifier = Modifier.size(20.dp),
                        ) {
                            Icon(Icons.Default.ShoppingCart, null)
                        }
                }
            )
        }

    ) {paddingValues ->
        Card(
            modifier = Modifier.padding(paddingValues).fillMaxWidth().padding(10.dp)
        ){
            Column(
                modifier = Modifier.padding(10.dp)
                    .verticalScroll(rememberScrollState()),
            ) {
            Card (
            ) {
                AsyncImage(
                    model = shopViewModel.product.find { it.id == id }?.imageUrl?:"https://images.unsplash.com/photo-1495707902641-75cac588d2e9",
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth().height(300.dp),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(15.dp))
                Text("Open the Product Page",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.clickable(
                        onClick = {
                            val url = "https://www.apple.com/in/shop/buy-iphone/iphone-15-pro"
//                            val url = "https://gopro.com/en/in/shop/cameras/hero12-black/CHDHX-121-master.html"
                            navController.navigate(
                                "webview/${URLEncoder.encode(url,"UTF-8")}"
                            )
                        }
                    ))
                Text(
                    text = shopViewModel.product.find { it.id == id }?.name?:"",
                    style = MaterialTheme.typography.titleMedium,
                )

                Spacer(modifier = Modifier.height(15.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(Color(0xFF388E3C))
                            .padding(6.dp,2.dp),
                        contentAlignment = Alignment.Center
                    ){
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = shopViewModel.product.find { it.id == id }?.rating.toString()?:"0",
                                color = Color.White,
                                fontSize = 15.sp
                            )

                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(15.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(6.dp))

                    Text(
                        text = "ratings",
                        fontSize = 15.sp,
                        color = Color.Gray
                    )
                    IconButton(
                        onClick = {
                            if(!shopViewModel.wishList.containsKey(id))
                                shopViewModel.addToWishList(id.toString())
                            else
                                shopViewModel.removeTOWishList(id.toString())
                        }
                    ) {
                        Icon(
                            imageVector =
                                if (shopViewModel.wishList.containsKey(id))
                                    Icons.Default.Favorite
                                else
                                    Icons.Default.FavoriteBorder,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp),
                            tint = if (shopViewModel.wishList.containsKey(id)) Color.Red
                            else Color.Gray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = shopViewModel.product.find { it.id==id }?.brand?:"",
                    style = MaterialTheme.typography.displayMedium
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = shopViewModel.product.find { it.id == id }?.description?:"",

                )

                Spacer(modifier = Modifier.height(15.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.End
                ) {
                    Text(
                        text = shopViewModel.product.find { it.id == id }?.stock.toString()+" Items Available",
                        style = MaterialTheme.typography.titleSmallEmphasized
                    )
                }

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "$ "+shopViewModel.product.find { it.id == id }?.price.toString(),
                    style = MaterialTheme.typography.displayMediumEmphasized
                )

                Spacer(modifier = Modifier.height(20.dp))

                if (shopViewModel.cart.containsKey(id)) {
                    QuantityControl(shopViewModel,id.toString())
                } else {
                    IconButton(
                        onClick = {
                            shopViewModel.addToCart(id.toString())
                        },
                        modifier = Modifier.size(20.dp),
                        enabled = (shopViewModel.product.find { it.id == id }?.stock
                            ?: 0) > 0
                    ) {
                        Icon(Icons.Default.ShoppingCart, null)
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth()
                            .background(Color.White)
                            .clickable(
                                onClick = {
                                    if(shopViewModel.cart.containsKey(id)){
//                                        bottomNavViewModel.toCart()
                                        navController.navigate(Screens.Cart.screen)
                                    }
                                    else{
                                        shopViewModel.addToCart(id.toString())
                                    }
                                },
                                enabled = shopViewModel.product.find { it.id == id }?.stock?.let { (it>0)?:false } == true
                            ).padding(vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,

                    ) {
                        if (shopViewModel.cart.containsKey(id)){
                            Text("Go to Cart")
                        }
                        else if(shopViewModel.product.find { it.id ==id }?.stock?.toInt() !=0){
                            Text("Add to Cart")
                        }
                        else{
                            Text("Out of Stock")
                        }
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}
