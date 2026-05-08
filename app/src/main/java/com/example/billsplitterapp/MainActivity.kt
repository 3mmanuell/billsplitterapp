package com.example.billsplitterapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.billsplitterapp.navigation.AppNavHost
import com.example.billsplitterapp.ui.theme.BillSplitterAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BillSplitterAppTheme {
                AppNavHost()
            }
        }
    }
}
