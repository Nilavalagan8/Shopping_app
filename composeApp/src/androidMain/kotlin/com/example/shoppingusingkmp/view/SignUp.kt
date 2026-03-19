package com.example.shoppingusingkmp.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.shoppingusingkmp.viewModel.AuthViewModel

@Composable
fun SignUp(viewModel: AuthViewModel){

    Box(
        modifier = Modifier.fillMaxSize()
    )
    {
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            OutlinedTextField(
                value = viewModel.userName,
                onValueChange = {viewModel.userName = it},
                label = { Text("Name") },
                singleLine = true,
            )

            OutlinedTextField(
                value = viewModel.email,
                onValueChange = {viewModel.email = it},
                label = { Text("Email") },
                singleLine = true,
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = viewModel.passWord,
                onValueChange = {viewModel.passWord = it},
                label = {Text("Password")},
                singleLine = true,
                visualTransformation = PasswordVisualTransformation()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Text(
                    text = "LogIn",
                    modifier = Modifier.clickable(
                        onClick = {
                            viewModel.toLogin()
                        }
                    ),
                    color = Color.Blue
                )

                Spacer(modifier = Modifier.width(150.dp))

                Button(
                    onClick = {
                        viewModel.register()
                    },
                ) {
                    Text("SignUp")
                }

            }
        }
    }
}