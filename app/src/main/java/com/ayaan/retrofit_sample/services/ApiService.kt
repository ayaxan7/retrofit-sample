package com.ayaan.retrofit_sample.services

import com.ayaan.retrofit_sample.data.Post
import retrofit2.http.GET

interface ApiService {
    @GET("posts")
    suspend fun getPosts(): List<Post>
}