package com.example.shoppingusingkmp.view

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.content.contentReceiver
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddTask
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.shoppingusingkmp.data.model.Screens
import com.example.shoppingusingkmp.viewModel.BottomNavViewModel
import com.example.shoppingusingkmp.viewModel.ShopViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun OrderDetails(shopViewModel: ShopViewModel,bottomNavViewModel: BottomNavViewModel, navController: NavController,id: String){
    Log.d("Order","Order--"+id.toString())
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Order Details") },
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

                )
        }

    ) { paddingValues ->
        Column(
            modifier = Modifier.padding(paddingValues).padding(5.dp)
        ) {
//            Log.d("Order","Order--1"+id.toString())
            val product = shopViewModel.product.find { it.id == id }
//            Log.d("Order","Order--2"+id.toString())
            val orderedProduct = shopViewModel.orders.find { it.id == id }
//            Log.d("Order","Order--3"+id.toString())
            Card(
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(4.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 6.dp)
                    .clickable(
                        onClick = {
//                            bottomNavViewModel.toProductPageFromOrder(id)
                            navController.navigate("${Screens.ProuctDetail.screen}/${product?.id}")
                        }
                    )
            ) {
                Row(
                    modifier = Modifier.background(Color.White).padding(12.dp)
                ) {
                    AsyncImage(
                        model = shopViewModel.product.find { it.id == product?.id }?.imageUrl,
                        contentDescription = product?.name,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .size(90.dp)
                            .clip(RoundedCornerShape(8.dp))
                    )
                    Spacer(modifier = Modifier.width(12.dp))

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = product?.name?:"",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium,
                            maxLines = 2
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = product?.price.toString(),
                            color = Color.Black,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 16.sp
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                    }
                }

            }

            Spacer(modifier = Modifier.height(8.dp))

            HorizontalDivider()

            Spacer(modifier = Modifier.height(8.dp))

            Card(
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(4.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Column(
                    modifier = Modifier.background(Color.White)
                ) {

                    Text("Price Details",
                        color = Color.Black,
                        style = MaterialTheme.typography.displaySmall
                        )

                    Spacer(modifier = Modifier.height(3.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth().padding(6.dp),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column() {
                            Text(
                                text = "Quantity",
                                color = Color.Gray
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = "Price ",
                                color = Color.Gray,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = "Price ",
                                color = Color.Black,
                                style = MaterialTheme.typography.titleMediumEmphasized
                            )
                        }

                        Spacer(modifier = Modifier.width(5.dp))
//                        VerticalDivider()
                        Spacer(modifier = Modifier.width(5.dp))

                        Column() {
                            Text(
                                text = orderedProduct?.count.toString(),
                                color = Color.Gray
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = orderedProduct?.price.toString(),
                                color = Color.Gray,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = "$ "+(orderedProduct?.count?.times(orderedProduct.price)).toString(),
                                color = Color.Black,
                                style = MaterialTheme.typography.titleMediumEmphasized
                            )
                        }
                    }

                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            HorizontalDivider()

            Spacer(modifier = Modifier.height(8.dp))

            Card(
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(4.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .clickable(
                        onClick = {
                            bottomNavViewModel.toHome()
                        }
                    )
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth().padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                ) {
                    Text("Shop More")
                }

            }
        }

    }
}