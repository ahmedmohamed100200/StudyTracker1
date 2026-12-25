package com.example.studytracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.studytracker.data.local.StudyDatabase
import com.example.studytracker.data.repository.TopicRepository
import com.example.studytracker.model.Topic
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TopicViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: TopicRepository

    val topics: StateFlow<List<Topic>>

    init {
        val topicDao = StudyDatabase.getInstance(application).topicDao()
        repository = TopicRepository(topicDao)
        topics = repository.allTopics.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList(),
        )
    }

    fun getTopicById(id: String): Topic? {
        return topics.value.find { it.id == id }
    }

    fun addTopic(title: String, note: String) {
        viewModelScope.launch {
            repository.addTopic(title, note)
        }
    }

    fun toggleTopicDone(topic: Topic) {
        viewModelScope.launch {
            repository.toggleTopicDone(topic)
        }
    }

    fun deleteTopic(topic: Topic) {
        viewModelScope.launch {
            repository.deleteTopic(topic)
        }
    }

    fun deleteTopicById(id: String) {
        viewModelScope.launch {
            repository.deleteTopicById(id)
        }
    }
}
