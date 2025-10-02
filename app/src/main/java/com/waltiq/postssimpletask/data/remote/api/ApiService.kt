package com.waltiq.postssimpletask.data.remote.api

import com.waltiq.postssimpletask.data.remote.models.response.PostModel
import retrofit2.http.GET

interface ApiService {

    @GET("posts")
    suspend fun getPosts(
    ): ArrayList<PostModel>

}