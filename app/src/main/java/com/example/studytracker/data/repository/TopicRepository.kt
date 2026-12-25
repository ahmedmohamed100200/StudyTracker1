package com.example.studytracker.data.repository

import com.example.studytracker.data.local.dao.TopicDao
import com.example.studytracker.data.local.entity.TopicEntity
import com.example.studytracker.data.local.entity.toDomainModel
import com.example.studytracker.data.local.entity.toEntity
import com.example.studytracker.model.Topic
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TopicRepository(private val topicDao: TopicDao) {

    val allTopics: Flow<List<Topic>> = topicDao.getAllTopics().map { entities ->
        entities.map { it.toDomainModel() }
    }

    suspend fun insertTopic(topic: Topic) {
        topicDao.insertTopic(topic.toEntity())
    }

    suspend fun addTopic(title: String, note: String) {
        val entity = TopicEntity(
            title = title,
            note = note,
            isDone = false,
        )
        topicDao.insertTopic(entity)
    }

    suspend fun updateTopic(topic: Topic) {
        topicDao.updateTopic(topic.toEntity())
    }

    suspend fun toggleTopicDone(topic: Topic) {
        val updatedTopic = topic.copy(isDone = !topic.isDone)
        topicDao.updateTopic(updatedTopic.toEntity())
    }

    suspend fun deleteTopic(topic: Topic) {
        topicDao.deleteTopic(topic.toEntity())
    }

    suspend fun deleteTopicById(id: String) {
        topicDao.deleteTopicById(id)
    }
}
