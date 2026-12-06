package com.example.studytracker.viewmodel

import androidx.lifecycle.ViewModel
import com.example.studytracker.model.Topic
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TopicViewModel : ViewModel() {

    private val _topics = MutableStateFlow(
        listOf(
            Topic(
                title = "Kotlin Basics",
                isDone = true,
                note = "Learn Kotlin variables and functions",
            ),
            Topic(
                title = "Jetpack Compose",
                isDone = false,
                note = "Learn how to build UI",
            ),
            Topic(
                title = "Kotlin OOP",
                isDone = true,
                note = "Learn classes and inheritance",
            ),
            Topic(
                title = "Android Development",
                isDone = true,
                note = "Learn Android development",
            ),
            Topic(
                title = "Functions in Kotlin",
                isDone = true,
                note = "Learn Kotlin functions",
            ),
        ),
    )

    val topics: StateFlow<List<Topic>> = _topics.asStateFlow()

    fun addTopic(title: String, note: String) {
        val newTopic = Topic(
            title = title,
            isDone = false,
            note = note,
        )
        _topics.update { currentTopics ->
            currentTopics + newTopic
        }
    }
}
