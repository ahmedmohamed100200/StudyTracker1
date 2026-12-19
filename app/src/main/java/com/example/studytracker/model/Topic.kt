package com.example.studytracker.model

import java.util.UUID

data class Topic(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val isDone: Boolean = false,
    val description: String,
)
