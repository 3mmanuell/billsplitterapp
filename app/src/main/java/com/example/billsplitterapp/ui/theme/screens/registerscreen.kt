package com.example.billsplitterapp.ui.theme.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.billsplitterapp.data.AuthViewModel
import com.example.billsplitterapp.navigation.ROUTE_LOGIN
import com.example.billsplitterapp.ui.theme.BillSplitterAppTheme

@Composable
fun RegisterScreen(navController: NavHostController) {
    var name by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    
    // Validation states
    var nameError by remember { mutableStateOf(false) }
    var phoneError by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf(false) }
    var passwordError by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val authViewModel = AuthViewModel(navController, context)
    val isLoading = authViewModel.isLoading.value

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "Create Account", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text(text = "Sign up to start splitting", fontSize = 16.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(32.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { 
                    name = it 
                    nameError = false
                },
                label = { Text("Full Name", color = Color.White) },
                leadingIcon = { Icon(Icons.Default.Person, contentDescription = "Name", tint = Color.Red) },
                isError = nameError,
                supportingText = { if (nameError) Text("Name is required", color = Color.Red) },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = Color.Red,
                    unfocusedBorderColor = Color.Gray,
                    errorBorderColor = Color.Red,
                    focusedLabelColor = Color.Red,
                    unfocusedLabelColor = Color.White,
                    cursorColor = Color.Red
                )
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = phoneNumber,
                onValueChange = { 
                    phoneNumber = it 
                    phoneError = false
                },
                label = { Text("Phone Number", color = Color.White) },
                leadingIcon = { Icon(Icons.Default.Phone, contentDescription = "Phone Number", tint = Color.Red) },
                isError = phoneError,
                supportingText = { if (phoneError) Text("Valid phone number required", color = Color.Red) },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = Color.Red,
                    unfocusedBorderColor = Color.Gray,
                    errorBorderColor = Color.Red,
                    focusedLabelColor = Color.Red,
                    unfocusedLabelColor = Color.White,
                    cursorColor = Color.Red
                )
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = email,
                onValueChange = { 
                    email = it 
                    emailError = false
                },
                label = { Text("Email", color = Color.White) },
                leadingIcon = { Icon(Icons.Default.Email, contentDescription = "Email", tint = Color.Red) },
                isError = emailError,
                supportingText = { if (emailError) Text("Enter a valid email", color = Color.Red) },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = Color.Red,
                    unfocusedBorderColor = Color.Gray,
                    errorBorderColor = Color.Red,
                    focusedLabelColor = Color.Red,
                    unfocusedLabelColor = Color.White,
                    cursorColor = Color.Red
                )
            )
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { 
                    password = it 
                    passwordError = false
                },
                label = { Text("Password", color = Color.White) },
                leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Password", tint = Color.Red) },
                isError = passwordError,
                supportingText = { if (passwordError) Text("Password must be at least 6 characters", color = Color.Red) },
                modifier = Modifier.fillMaxWidth(),
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = Color.Red,
                    unfocusedBorderColor = Color.Gray,
                    errorBorderColor = Color.Red,
                    focusedLabelColor = Color.Red,
                    unfocusedLabelColor = Color.White,
                    cursorColor = Color.Red
                )
            )
            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    if (name.isBlank()) nameError = true
                    if (phoneNumber.length < 10) phoneError = true
                    if (!email.contains("@")) emailError = true
                    if (password.length < 6) passwordError = true
                    
                    if (!nameError && !phoneError && !emailError && !passwordError) {
                        authViewModel.signup(name, phoneNumber, email, password)
                    }
                },
                enabled = !isLoading,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red,
                    contentColor = Color.White
                )
            ) {
                Text("Register", fontWeight = FontWeight.Bold)
            }

            TextButton(onClick = { navController.navigate(ROUTE_LOGIN) }) {
                Text("Already have an account? Login", color = Color.Red)
            }
        }
        
        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f)),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = Color.Red)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegisterScreenPreview() {
    BillSplitterAppTheme {
        RegisterScreen(rememberNavController())
    }
}
