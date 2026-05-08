package com.example.billsplitterapp.data

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MpesaViewModel : ViewModel() {
    var isProcessing = mutableStateOf(false)

    fun performStkPush(context: Context, phoneNumber: String, amount: Double) {
        if (phoneNumber.length < 10) {
            Toast.makeText(context, "Invalid phone number", Toast.LENGTH_SHORT).show()
            return
        }

        isProcessing.value = true
        
        // Simulating the M-Pesa STK Push process
        CoroutineScope(Dispatchers.Main).launch {
            Toast.makeText(context, "Requesting STK Push for Ksh $amount...", Toast.LENGTH_SHORT).show()
            
            // Simulate network delay
            delay(3000)
            
            isProcessing.value = false
            Toast.makeText(context, "Payment of Ksh $amount from $phoneNumber successful!", Toast.LENGTH_LONG).show()
            
            // In a real app, you would now update the Bill status in Firebase to "Paid"
        }
    }
}
