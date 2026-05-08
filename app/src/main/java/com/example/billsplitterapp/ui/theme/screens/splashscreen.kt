package com.example.billsplitterapp.ui.theme.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.billsplitterapp.data.AuthViewModel
import com.example.billsplitterapp.navigation.ROUTE_DASHBOARD
import com.example.billsplitterapp.navigation.ROUTE_LOGIN
import com.example.billsplitterapp.navigation.ROUTE_SPLASH
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavHostController) {
    val context = LocalContext.current
    val authViewModel = AuthViewModel(navController, context)
    
    LaunchedEffect(key1 = true) {
        delay(3000)
        if (authViewModel.isUserLoggedIn()) {
            navController.navigate(ROUTE_DASHBOARD) {
                popUpTo(ROUTE_SPLASH) { inclusive = true }
            }
        } else {
            navController.navigate(ROUTE_LOGIN) {
                popUpTo(ROUTE_SPLASH) { inclusive = true }
            }
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Bill Splitter",
            color = Color.Red,
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
