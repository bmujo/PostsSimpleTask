package com.waltiq.postssimpletask.data.remote.repository

import com.waltiq.postssimpletask.data.remote.models.response.PostModel

interface AppRepository {

    suspend fun getPosts(): ArrayList<PostModel>
}