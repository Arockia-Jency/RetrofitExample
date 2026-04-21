package com.example.retrofitexample.ui.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.retrofitexample.data.model.User
import com.example.retrofitexample.data.repository.UserRepository
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class UserViewModel : ViewModel() {
    private val repository = UserRepository()
    val usersList = MutableLiveData<List<User>>()
    val error = MutableLiveData<String>()

    fun fetchUsers() {
        repository.getUsers().enqueue(object : Callback<List<User>> {
            override fun onResponse(call: Call<List<User>>, response: Response<List<User>>) {
                if (response.isSuccessful) {
                    usersList.value = response.body()
                } else {
                    error.value = "Error: ${response.code()}"
                }
            }

            override fun onFailure(call: Call<List<User>>, t: Throwable) {
                error.value = t.message
            }
        })
    }
}