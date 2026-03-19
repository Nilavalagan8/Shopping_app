package com.example.shoppingusingkmp.view

import android.graphics.drawable.Icon
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.shoppingusingkmp.R
import com.example.shoppingusingkmp.data.model.Screens
import com.example.shoppingusingkmp.functions.AlertDialog
import com.example.shoppingusingkmp.viewModel.AuthViewModel
import com.example.shoppingusingkmp.viewModel.BottomNavViewModel
import com.example.shoppingusingkmp.viewModel.ShopViewModel

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun Profile(shopViewModel: ShopViewModel,viewModel: AuthViewModel,bottomNavViewModel: BottomNavViewModel,navController: NavController){
    var imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) {Uri->
        Uri?.let {
            viewModel.setImage(it.toString())
        }
    }
    var showAlertDialog by remember {mutableStateOf(false)}
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState())
    ){

        Text(
            "Profile",
            style = MaterialTheme.typography.displaySmallEmphasized
        )

        Row(
            modifier = Modifier.fillMaxWidth().height(300.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ){
            AsyncImage(
                model = viewModel.selectedImageUri.value?:R.drawable.outline_person_24,
                contentDescription = null,
                modifier = Modifier.size(200.dp)
                    .clip(CircleShape)
                    .background(Color.LightGray)
                    .clickable(
                        onClick = {
                            imagePicker.launch(
                                PickVisualMediaRequest(
                                    ActivityResultContracts.PickVisualMedia.ImageOnly
                                )
                            )
                        }
                    ),
                contentScale = ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.height(50.dp))

        Card(
            modifier = Modifier.fillMaxWidth().height(40.dp)
                .clickable(
                    onClick = {
//                        bottomNavViewModel.toOrders()
                        navController.navigate(Screens.Orders.screen)

                    }
                ),
        ) {
            Row(
                modifier = Modifier.fillMaxSize().padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Orders")
                Icon(Icons.AutoMirrored.Filled.ArrowForwardIos, null)
            }
        }
        Spacer(modifier = Modifier.height(30.dp))
        Card(
            modifier = Modifier.fillMaxWidth()
                .clickable(
                    onClick = {
                        showAlertDialog = true
                    }
                )
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(5.dp)
                    .padding(vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("LOG OUT")
            }
            if(showAlertDialog){
                AlertDialog("LogOut","Confirmation for Logout",viewModel,{showAlertDialog = false})
            }
        }
    }
}