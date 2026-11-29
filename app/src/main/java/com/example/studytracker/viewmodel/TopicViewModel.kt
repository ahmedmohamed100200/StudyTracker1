package com.example.studytracker.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.studytracker.model.Topic

class TopicViewModel : ViewModel() {
    val topics = mutableStateListOf(
        Topic(
            title = "Kotlin Basics",
            isDone = true,
            description = "Learn Kotlin variables and functions",
        ),
        Topic(
            title = "Jetpack Compose",
            isDone = false,
            description = "Learn how to build UI",
        ),
        Topic(
            title = "Kotlin OOP",
            isDone = true,
            description = "Learn classes and inheritance",
        ),
        Topic(
            title = "Android Development",
            isDone = true,
            description = "Learn Android development",
        ),
        Topic(
            title = "Functions in Kotlin",
            isDone = true,
            description = "Learn Kotlin functions",
        ),
    )

    fun getTopic(id: String): Topic? {
        return topics.find { it.id == id }
    }

    fun addTopic(title: String, description: String) {
        topics.add(
            Topic(
                title = title,
                isDone = false,
                description = description,
            )
        )
    }

    fun toggleTopicDone(id: String) {
        val index = topics.indexOfFirst { it.id == id }
        if (index != -1) {
            val topic = topics[index]
            topics[index] = topic.copy(isDone = !topic.isDone)
        }
    }

    fun deleteTopic(id: String) {
        topics.removeAll { it.id == id }
    }
}
