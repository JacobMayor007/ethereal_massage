package com.example.jetpackpractice.auth.repository

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser

class AuthRepository(private val auth: FirebaseAuth = FirebaseAuth.getInstance()) {

    fun currentUser(): FirebaseUser? {
        return auth.currentUser
    }

    fun login(email: String, password: String, callback: (Boolean, String?) -> Unit) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                   Log.e("AuthRepository", "Login successful")
                    callback(true, null)
                } else {
                    callback(false, task.exception?.message)
                }
            }
    }

    fun register(email: String, password: String, callback: (Boolean, String?) -> Unit) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Log.e("AuthRepository", "Login successful")
                    callback(true, null)
                } else {
                    callback(false, task.exception?.message)
                }
            }
    }

    fun resetPasswordEmail(email: String, callback: (Boolean, String?) -> Unit){
        auth.sendPasswordResetEmail(email).addOnCompleteListener { task ->{
                if(task.isSuccessful){
                    callback(true, null)
                }else{
                    callback(false, task.exception?.message)
                }
            }
        }
    }
}