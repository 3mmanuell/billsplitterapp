package com.example.billsplitterapp.data

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.navigation.NavHostController
import com.example.billsplitterapp.navigation.ROUTE_LOGIN
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class BillViewModel(var navController: NavHostController, var context: Context) {
    private val mAuth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }

    fun saveBill(totalAmount: Double, numberOfPeople: Int, amountPerPerson: Double) {
        val currentUser = mAuth.currentUser
        if (currentUser == null) {
            navController.navigate(ROUTE_LOGIN)
            return
        }

        val userId = currentUser.uid
        val billId = System.currentTimeMillis().toString()
        val bill = Bill(billId, totalAmount, numberOfPeople, amountPerPerson)

        val reference = FirebaseDatabase.getInstance().getReference("Bills/$userId/$billId")
        reference.setValue(bill).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(context, "Bill saved successfully", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "Failed to save bill: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun fetchBills(bills: SnapshotStateList<Bill>): SnapshotStateList<Bill> {
        val currentUser = mAuth.currentUser
        if (currentUser == null) {
            navController.navigate(ROUTE_LOGIN)
            return bills
        }

        val userId = currentUser.uid
        val reference = FirebaseDatabase.getInstance().getReference("Bills/$userId")

        reference.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                bills.clear()
                for (billSnapshot in snapshot.children) {
                    val bill = billSnapshot.getValue(Bill::class.java)
                    if (bill != null) {
                        bills.add(bill)
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(context, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })
        return bills
    }
}
