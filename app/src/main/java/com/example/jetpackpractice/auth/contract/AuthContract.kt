package com.example.jetpackpractice.auth.contract

import com.example.jetpackpractice.auth.model.User
import com.google.firebase.auth.FirebaseUser

interface AuthContract {

    interface View{
        fun userLoadInfo(user: User)

        fun showError(error: String?)

        fun showLoading()

        fun hideLoading()

        fun navigate()
    }

    interface Presenter{

        fun login(email: String, password: String)

        fun register(email: String, password: String)

        fun currentUser(): FirebaseUser?

        fun resetPasswordEmail(email: String)
    }
}