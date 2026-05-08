package com.example.billsplitterapp.ui.theme.screens

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.billsplitterapp.data.BillViewModel
import com.example.billsplitterapp.ui.theme.BillSplitterAppTheme
import com.example.billsplitterapp.utils.ReceiptScanner

@Composable
fun BillScreen(navController: NavHostController) {
    var totalBill by remember { mutableStateOf("") }
    var individualSpent by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    
    // Validation States
    var totalBillError by remember { mutableStateOf(false) }
    var peopleError by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val billViewModel = BillViewModel(navController, context)
    val focusManager = LocalFocusManager.current
    val scanner = remember { ReceiptScanner(context) }

    // Gallery Launcher for Receipt Scanning
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            scanner.scanReceipt(it, 
                onSuccess = { amount ->
                    if (amount != null) {
                        totalBill = amount.toString()
                        Toast.makeText(context, "Amount detected: Ksh $amount", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context, "Could not detect total amount automatically", Toast.LENGTH_LONG).show()
                    }
                },
                onFailure = { e ->
                    Toast.makeText(context, "Scanner Error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            Text(
                text = "Split Your Bill", 
                fontSize = 24.sp, 
                fontWeight = FontWeight.Bold, 
                color = Color.White,
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Receipt Scan Button
        Button(
            onClick = { galleryLauncher.launch("image/*") },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray)
        ) {
            Icon(Icons.Default.Search, contentDescription = null, tint = Color.Red)
            Spacer(modifier = Modifier.size(8.dp))
            Text("Scan Receipt (AI)", color = Color.White)
        }
        
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = totalBill,
            onValueChange = { 
                totalBill = it
                totalBillError = false
            },
            label = { Text("Total Bill Amount", color = Color.White) },
            isError = totalBillError,
            supportingText = {
                if (totalBillError) Text("Please enter a valid amount", color = Color.Red)
            },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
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
            value = individualSpent,
            onValueChange = { 
                individualSpent = it
                peopleError = false
            },
            label = { Text("Number of People", color = Color.White) },
            isError = peopleError,
            supportingText = {
                if (peopleError) Text("Minimum 1 person required", color = Color.Red)
            },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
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
                focusManager.clearFocus()
                val bill = totalBill.toDoubleOrNull()
                val people = individualSpent.toIntOrNull()

                // Enhanced Validation Logic
                if (bill == null || bill <= 0) {
                    totalBillError = true
                }
                if (people == null || people <= 0) {
                    peopleError = true
                }

                if (!totalBillError && !peopleError) {
                    val split = bill!! / people!!
                    result = "Each person should pay: Ksh ${"%.2f".format(split)}"
                    billViewModel.saveBill(bill, people, split)
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Red,
                contentColor = Color.White
            )
        ) {
            Text("Calculate & Save History", fontWeight = FontWeight.Bold)
        }

        if (result.isNotEmpty()) {
            Spacer(modifier = Modifier.height(32.dp))
            Text(
                text = result, 
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold, 
                color = Color.Red
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BillScreenPreview() {
    BillSplitterAppTheme {
        BillScreen(rememberNavController())
    }
}
