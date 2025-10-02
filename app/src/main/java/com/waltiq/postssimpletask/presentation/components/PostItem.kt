package com.waltiq.postssimpletask.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.waltiq.postssimpletask.data.remote.models.response.PostModel
import com.waltiq.postssimpletask.utils.ui.PostsThemePreview

@Composable
fun PostItem(post: PostModel) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(post.title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            Text(post.body, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@PostsThemePreview
@Composable
fun PostItemPreview() {
    PostItem(
        post = PostModel(
            id = 1,
            userId = 1,
            title = "Hello Compose Preview",
            body = "This is a sample body text to see how the PostItem card looks in both light and dark themes."
        )
    )
}
