package com.example.studytracker.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.studytracker.components.TopicDetailsTopBar
import com.example.studytracker.model.Topic

@Composable
fun TopicDetailsScreen(
    topic: Topic?,
    onBack: () -> Unit,
    onToggleDone: ((Topic) -> Unit)? = null,
    onDeleteTopic: ((Topic) -> Unit)? = null,
) {
    Scaffold(
        topBar = {
            TopicDetailsTopBar(
                onBack = onBack,
                onDelete = if (topic != null && onDeleteTopic != null) {
                    { onDeleteTopic(topic) }
                } else null,
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            if (topic == null) {
                Text(
                    text = "Topic not found.",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Red,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = onBack) {
                    Text("Go Back")
                }
            } else {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.Cyan,
                    ),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                    ) {
                        Text(
                            text = topic.title,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = if (topic.isDone) "Done" else "Not Done",
                            color = Color(0xFF2E7D32),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = topic.note,
                            fontSize = 16.sp,
                            color = Color.Gray,
                        )
                    }
                }

                if (onToggleDone != null) {
                    OutlinedButton(
                        onClick = { onToggleDone(topic) },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(
                            text = if (topic.isDone) "Mark as Not Done" else "Mark as Done",
                        )
                    }
                }

                if (onDeleteTopic != null) {
                    Button(
                        onClick = { onDeleteTopic(topic) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Red,
                        ),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text("Delete Topic")
                    }
                }
            }
        }
    }
}
