package com.example.retrofitexample.data.network

import com.example.retrofitexample.data.model.User
import retrofit2.Call
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    fun getUsers(): Call<List<User>>
}