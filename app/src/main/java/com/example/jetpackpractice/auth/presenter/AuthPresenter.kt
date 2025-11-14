package com.example.jetpackpractice.auth.presenter

import android.util.Log
import com.example.jetpackpractice.auth.contract.AuthContract
import com.example.jetpackpractice.auth.repository.AuthRepository
import com.google.firebase.auth.FirebaseUser

class AuthPresenter (private val view: AuthContract.View, private val authRepository: AuthRepository) : AuthContract.Presenter  {

    override fun currentUser(): FirebaseUser? {
        return authRepository.currentUser()
    }

    override fun login(email: String, password: String) {
        view.showLoading()
        authRepository.login(email, password){ success, error ->
            if(success){
                view.navigate()
                view.hideLoading()
            }else{
                view.hideLoading()
                view.showError(error)
            }
        }
    }

    override fun register(email: String, password: String) {
        view.showLoading()
        authRepository.register(email, password){
            success, error ->
            if(success){
                Log.e("AuthPresenter", "Register successful ")
                view.navigate()
                view.hideLoading()
            }else{
                Log.e("AuthPresenter", "Register successful ")
                view.hideLoading()
                view.showError(error)
            }
        }
    }

    override fun resetPasswordEmail(email: String) {
        view.showLoading()
        authRepository.resetPasswordEmail(email) { success, error ->
            if (success) {
                Log.e("AuthPresenter", "Reset password successful ")
                view.hideLoading()
            }else{
                Log.e("AuthPresenter", "Reset password successful ")
                view.hideLoading()
                view.showError(error)
            }
        }
    }
}