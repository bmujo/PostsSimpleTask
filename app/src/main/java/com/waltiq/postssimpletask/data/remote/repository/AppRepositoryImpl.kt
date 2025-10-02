package com.waltiq.postssimpletask.data.remote.repository

import com.waltiq.postssimpletask.data.remote.api.ApiService
import com.waltiq.postssimpletask.data.remote.models.response.PostModel

class AppRepositoryImpl(
    private val apiService: ApiService
) : AppRepository {

    override suspend fun getPosts(
    ): ArrayList<PostModel> {
        return apiService.getPosts()
            .filter { it.id < 50 } as ArrayList<PostModel>
    }
}