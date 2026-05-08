package com.example.billsplitterapp.data

data class Bill(
    val id: String = "",
    val totalAmount: Double = 0.0,
    val numberOfPeople: Int = 0,
    val amountPerPerson: Double = 0.0,
    val date: Long = System.currentTimeMillis()
)
