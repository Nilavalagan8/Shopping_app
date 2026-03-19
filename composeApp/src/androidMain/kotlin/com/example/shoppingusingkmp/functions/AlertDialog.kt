package com.example.shoppingusingkmp.functions

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.shoppingusingkmp.data.model.Screens
import com.example.shoppingusingkmp.viewModel.AuthViewModel
import com.example.shoppingusingkmp.viewModel.BottomNavViewModel
import com.example.shoppingusingkmp.viewModel.ShopViewModel

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun AlertDialog(
    title: String,
    text: String,
    viewModel: AuthViewModel,
    isShowFalse: () -> Unit
){

    AlertDialog(
        onDismissRequest = { isShowFalse() },
        title = { Text(title) },
        text = { Text(text) },
        confirmButton = {
            TextButton(onClick = {
                isShowFalse()
                viewModel.loggOut()
            }) {
                Text("Yes")
            }
        },
        dismissButton = {
            TextButton(onClick = { isShowFalse() }) {
                Text("Cancel")
            }
        }
    )
}

@Composable
fun AlertDialog(
    title: String,
    text: String,
    viewModel: BottomNavViewModel,
    navController: NavController,
    isShowFalse: () -> Unit
){

    AlertDialog(
        onDismissRequest = { isShowFalse() },
        title = { Text(title) },
        text = { Text(text) },
        confirmButton = {
            TextButton(onClick = {
                isShowFalse()
//                viewModel.toPayment()
                navController.navigate(Screens.Payments.screen)
            }) {
                Text("Yes")
            }
        },
        dismissButton = {
            TextButton(onClick = { isShowFalse() }) {
                Text("Cancel")
            }
        }
    )
}