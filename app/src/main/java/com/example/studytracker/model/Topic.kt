package com.example.studytracker.model

data class Topic(
    val title: String,
    val isDone: Boolean = false,
    val description: String,
)
