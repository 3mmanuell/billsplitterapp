package com.example.billsplitterapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.billsplitterapp.ui.theme.screens.BillScreen
import com.example.billsplitterapp.ui.theme.screens.DashboardScreen
import com.example.billsplitterapp.ui.theme.screens.HistoryScreen
import com.example.billsplitterapp.ui.theme.screens.LoginScreen
import com.example.billsplitterapp.ui.theme.screens.RecurringBillsScreen
import com.example.billsplitterapp.ui.theme.screens.RegisterScreen
import com.example.billsplitterapp.ui.theme.screens.SplashScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(ROUTE_SPLASH) {
            SplashScreen(navController)
        }
        composable(ROUTE_LOGIN) {
            LoginScreen(navController)
        }
        composable(ROUTE_REGISTER) {
            RegisterScreen(navController)
        }
        composable(ROUTE_DASHBOARD) {
            DashboardScreen(navController)
        }
        composable(ROUTE_BILL) {
            BillScreen(navController)
        }
        composable(ROUTE_HISTORY) {
            HistoryScreen(navController)
        }
        composable(ROUTE_RECURRING) {
            RecurringBillsScreen(navController)
        }
    }
}
