package com.example.firebase.auth.authviewmodel

import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth

class autviewmodel:ViewModel() {

    private val auth = FirebaseAuth.getInstance()

    fun login(email: String, password: String,onResult
    :(Boolean,String?)->Unit) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->    // after it send emial and password and it give us succes or fail  then we use this
                if (task.isSuccessful) {
                    onResult(true,null)
                } else {
                    val friendlyMsg=getCustomErrorMessage(task.exception!!)
                    onResult(false,friendlyMsg)
                }
            }


    }
    fun signup(email: String, password: String,onResult:(Boolean,String?)->Unit) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    onResult(true,null)
                } else {
                    val friendlyMsg=getCustomErrorMessage(task.exception!!)
                    onResult(false,friendlyMsg)
                }
            }

    }
    fun isUserLoggedIn(): Boolean {
        return auth.currentUser != null
    }
    fun logout() {
        auth.signOut()
    }

    fun getCustomErrorMessage(exception:Exception):String {
        val errorCode =
            (exception as? com.google.firebase.auth.FirebaseAuthException)?.errorCode// authentication  related error
    return when (errorCode) {
        "ERROR_INVALID_EMAIL" -> "Invalid email address."
        "ERROR_WRONG_PASSWORD" -> "Invalid password."
        "ERROR_USER_NOT_FOUND" -> "User not found."
        "ERROR_EMAIL_ALREADY_IN_USE" -> "Email already in use."
        "ERROR_WEAK_PASSWORD" -> "Password should be at least 6 characters."
        "ERROR_TOO_MANY_REQUESTS" -> "Too many requests. Please try again later"
        else -> "Failed.Please check your details"

    }
    }

}