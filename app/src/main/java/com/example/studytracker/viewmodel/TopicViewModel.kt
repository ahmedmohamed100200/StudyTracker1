package com.example.studytracker.viewmodel

import androidx.lifecycle.ViewModel
import com.example.studytracker.model.Topic
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TopicViewModel : ViewModel() {

    private val _topics = MutableStateFlow(
        listOf(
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
        ),
    )

    val topics: StateFlow<List<Topic>> = _topics.asStateFlow()

    fun getTopicById(id: String): Topic? {
        return _topics.value.find { it.id == id }
    }

    fun addTopic(title: String, description: String) {
        val newTopic = Topic(
            title = title,
            isDone = false,
            description = description,
        )
        _topics.value += newTopic
    }
}
