package com.example.retrofitexample.data.repository

import com.example.retrofitexample.data.network.RetrofitInstance

class UserRepository {
    fun getUsers() = RetrofitInstance.api.getUsers()
}