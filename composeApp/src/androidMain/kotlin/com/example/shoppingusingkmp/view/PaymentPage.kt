package com.example.shoppingusingkmp.view

import android.R
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.shoppingusingkmp.viewModel.BottomNavViewModel
import com.example.shoppingusingkmp.viewModel.ShopViewModel

@Composable
fun PaymentPage(
    shopViewModel: ShopViewModel,
    bottomNavViewModel: BottomNavViewModel,
    navController: NavController
){
    val context = LocalContext

    val upiLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {result->
        val response = result.data?.getStringExtra("response")?:""
        when {
            response.contains("SUCCESS", ignoreCase = true) -> {
                shopViewModel.addToOrders()
                bottomNavViewModel.toHome()
            }
            response.contains("FAILURE", ignoreCase = true) -> {
               navController.popBackStack()
            }
            else -> {

            }
        }
    }
    Column(
        modifier = Modifier.fillMaxWidth().padding(12.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Card(
            modifier = Modifier.fillMaxWidth().padding(4.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                val price =
                    shopViewModel.totalSelectedCartPrice.value
                Text(
                    text = "$ "+price.toString(),
                    style = MaterialTheme.typography.displayMedium
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Card(
            modifier = Modifier.fillMaxWidth().padding(4.dp)
        ) {
            Column() {
                Text(
                    text = "Payment Option ",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    Modifier
                        .fillMaxWidth()
                        .clickable { shopViewModel.selectedPaymentOption.value = "COD" }
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = shopViewModel.selectedPaymentOption.value == "COD",
                        onClick = { shopViewModel.selectedPaymentOption.value= "COD" }
                    )
                    Text("Cash on Delivery")
                }

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    Modifier
                        .fillMaxWidth()
                        .clickable { shopViewModel.selectedPaymentOption.value = "UPI" }
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = shopViewModel.selectedPaymentOption.value == "UPI",
                        onClick = { shopViewModel.selectedPaymentOption.value= "UPI" }
                    )
                    Text("UPI")
                }
                if (shopViewModel.selectedPaymentOption.value == "UPI") {
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        OutlinedButton(onClick = {
                            val uri = buildUpiUri(shopViewModel.totalSelectedCartPrice.value.toString())
                            val intent = Intent(Intent.ACTION_VIEW, uri)
                            intent.setPackage("com.google.android.apps.nbu.paisa.user")
                            upiLauncher.launch(intent)
                        }) {
                            Text("GPay")
                        }

                        OutlinedButton(onClick = {
                            val uri = buildUpiUri(shopViewModel.totalSelectedCartPrice.value.toString())
                            val intent = Intent(Intent.ACTION_VIEW, uri)
                            intent.setPackage("com.phonepe.app")
                            upiLauncher.launch(intent)
                        }) {
                            Text("PhonePe")
                        }

                        OutlinedButton(onClick = {
                            val uri = buildUpiUri(shopViewModel.totalSelectedCartPrice.value.toString())
                            val intent = Intent(Intent.ACTION_VIEW, uri)
                            upiLauncher.launch(intent)
                        }) {
                            Text("Other")
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    Modifier
                        .fillMaxWidth()
                        .clickable { shopViewModel.selectedPaymentOption.value = "CARD" }
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = shopViewModel.selectedPaymentOption.value == "CARD",
                        onClick = { shopViewModel.selectedPaymentOption.value= "CARD" }
                    )
                    Text("Pay by CARD")
                }

                Button(
                    onClick = {
                        when(shopViewModel.selectedPaymentOption.value){
                            "COD"->{
                                shopViewModel.addToOrders()
                                bottomNavViewModel.toHome()
                            }

                            "UPI"->{
                                val uri = buildUpiUri(shopViewModel.totalSelectedCartPrice.value.toString())
                                val intent = Intent(Intent.ACTION_VIEW, uri)
                                upiLauncher.launch(intent)
                            }

                            "CARD"->{
                                shopViewModel.addToOrders()
                                bottomNavViewModel.toHome()
                            }
                            else->{

                            }
                        }
                    }
                ) {
                    Text("Pay")
                }
            }
        }
    }
}

fun buildUpiUri(amount: String): Uri {
    return Uri.parse(
        "upi://pay?" +
                "pa=nilavalaganr4@okicici" +
                "&pn=Test Shop" +
                "&am=1.00" +
                "&tn=Order Payment" +
                "&tid=TXN${System.currentTimeMillis()}" +
                "&cu=INR"
    )
}