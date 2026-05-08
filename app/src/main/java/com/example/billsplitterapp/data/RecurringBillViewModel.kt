package com.example.billsplitterapp.data

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.navigation.NavHostController
import com.example.billsplitterapp.navigation.ROUTE_LOGIN
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class RecurringBillViewModel(var navController: NavHostController, var context: Context) {
    private val mAuth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }

    fun addRecurringBill(name: String, amount: Double, frequency: String, dueDate: String) {
        val currentUser = mAuth.currentUser
        if (currentUser == null) {
            navController.navigate(ROUTE_LOGIN)
            return
        }

        val userId = currentUser.uid
        val billId = System.currentTimeMillis().toString()
        val recurringBill = RecurringBill(billId, name, amount, frequency, dueDate)

        val reference = FirebaseDatabase.getInstance().getReference("RecurringBills/$userId/$billId")
        reference.setValue(recurringBill).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(context, "Recurring bill added", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "Failed to add bill: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun fetchRecurringBills(bills: SnapshotStateList<RecurringBill>) {
        val currentUser = mAuth.currentUser
        if (currentUser == null) {
            navController.navigate(ROUTE_LOGIN)
            return
        }

        val userId = currentUser.uid
        val reference = FirebaseDatabase.getInstance().getReference("RecurringBills/$userId")

        reference.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                bills.clear()
                for (billSnapshot in snapshot.children) {
                    val bill = billSnapshot.getValue(RecurringBill::class.java)
                    if (bill != null) {
                        bills.add(bill)
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(context, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
    
    fun deleteRecurringBill(id: String) {
        val userId = mAuth.currentUser?.uid ?: return
        val reference = FirebaseDatabase.getInstance().getReference("RecurringBills/$userId/$id")
        reference.removeValue().addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(context, "Bill deleted", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
