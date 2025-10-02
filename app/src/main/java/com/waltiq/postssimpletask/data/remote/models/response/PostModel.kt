package com.waltiq.postssimpletask.data.remote.models.response

import com.google.gson.annotations.SerializedName

data class PostModel(
    @SerializedName("body")
    val body: String,
    @SerializedName("id")
    val id: Int,
    @SerializedName("title")
    val title: String,
    @SerializedName("userId")
    val userId: Int
)