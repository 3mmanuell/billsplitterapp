package com.example.billsplitterapp.data

data class RecurringBill(
    val id: String = "",
    val name: String = "",
    val amount: Double = 0.0,
    val frequency: String = "", // e.g., Monthly, Weekly
    val dueDate: String = "" // Day of month or week
)
