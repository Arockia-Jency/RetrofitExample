package com.example.retrofitexample.data.model

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val company: Company
)

data class Company(
    val name: String
)