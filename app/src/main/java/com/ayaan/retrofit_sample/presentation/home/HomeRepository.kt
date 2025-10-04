package com.ayaan.retrofit_sample.presentation.home

import com.ayaan.retrofit_sample.services.ApiService
import javax.inject.Inject

class HomeRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun getPosts()= apiService.getPosts()
}