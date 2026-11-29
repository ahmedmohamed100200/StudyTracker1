package com.example.studytracker.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface AppDestination : NavKey {

    @Serializable
    data object Home : AppDestination

    @Serializable
    data object AddTopic : AppDestination

    @Serializable
    data class TopicDetails(val topicId: String) : AppDestination
}
