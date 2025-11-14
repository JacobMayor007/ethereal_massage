package com.example.jetpackpractice.auth.model

data class User(
    val id: String? = "",
    val name: String? = "",
    val email: String? = "",
    val token: String? = "",
    var createdAt: Long? = null,
    val profileImageUrl: String? = "",
)