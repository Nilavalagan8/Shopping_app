package com.example.shoppingusingkmp.functions

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerIcon.Companion.Text
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shoppingusingkmp.viewModel.ShopViewModel

@Composable
fun QuantityControl(
   shopViewModel: ShopViewModel,
   id: String
){
    Row(
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        val prduct = shopViewModel.product.find { it.id == id }
        val stock = prduct?.stock?:0
        val count = shopViewModel.cart[id]?.count
        IconButton(
            onClick = {shopViewModel.countdecrease(id)},
        ) {
            Text("-", fontSize = 15.sp)
        }

        Text(
            text = shopViewModel.cart[id]?.count.toString(),
            modifier = Modifier.padding(horizontal = 8.dp),
            fontSize = 15.sp
        )

        IconButton(
            onClick = {shopViewModel.countIncrease(id)},
            enabled = stock >0
        ) {
            Text("+", fontSize = 15.sp)
        }
    }
}