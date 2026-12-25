package com.example.studytracker.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.studytracker.model.Topic
import java.util.UUID

@Entity(tableName = "topics")
data class TopicEntity(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val note: String,
    val isDone: Boolean = false,
)

fun TopicEntity.toDomainModel(): Topic {
    return Topic(
        id = id,
        title = title,
        isDone = isDone,
        note = note,
    )
}

fun Topic.toEntity(): TopicEntity {
    return TopicEntity(
        id = id,
        title = title,
        note = note,
        isDone = isDone,
    )
}
