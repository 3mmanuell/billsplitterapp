package com.example.billsplitterapp.data

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.mutableStateOf
import androidx.navigation.NavHostController
import com.example.billsplitterapp.navigation.ROUTE_DASHBOARD
import com.example.billsplitterapp.navigation.ROUTE_LOGIN
import com.example.billsplitterapp.navigation.ROUTE_REGISTER
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class AuthViewModel(var navController: NavHostController, var context: Context) {

    private val mAuth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }
    
    // Expose loading state for UX
    var isLoading = mutableStateOf(false)

    fun signup(name: String, phoneNumber: String, email: String, pass: String) {
        if (name.isBlank() || phoneNumber.isBlank() || email.isBlank() || pass.isBlank()) {
            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        isLoading.value = true
        mAuth.createUserWithEmailAndPassword(email, pass).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val userId = mAuth.currentUser?.uid
                val user = User(name, phoneNumber, email)
                val reference = FirebaseDatabase.getInstance().getReference("Users/$userId")

                reference.setValue(user).addOnCompleteListener { dbTask ->
                    isLoading.value = false
                    if (dbTask.isSuccessful) {
                        Toast.makeText(context, "Registration successful", Toast.LENGTH_SHORT).show()
                        navController.navigate(ROUTE_DASHBOARD) {
                             popUpTo(ROUTE_REGISTER) { inclusive = true }
                        }
                    } else {
                        Toast.makeText(context, "Database error: ${dbTask.exception?.message}", Toast.LENGTH_SHORT).show()
                    }
                }
            } else {
                isLoading.value = false
                Toast.makeText(context, "Registration failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun login(email: String, pass: String) {
        if (email.isBlank() || pass.isBlank()) {
            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        isLoading.value = true
        mAuth.signInWithEmailAndPassword(email, pass).addOnCompleteListener { task ->
            isLoading.value = false
            if (task.isSuccessful) {
                Toast.makeText(context, "Login successful", Toast.LENGTH_SHORT).show()
                navController.navigate(ROUTE_DASHBOARD) {
                    popUpTo(ROUTE_LOGIN) { inclusive = true }
                }
            } else {
                Toast.makeText(context, "Login failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun logout() {
        mAuth.signOut()
        navController.navigate(ROUTE_LOGIN) {
            popUpTo(0)
        }
    }

    fun isUserLoggedIn(): Boolean {
        return mAuth.currentUser != null
    }
}
