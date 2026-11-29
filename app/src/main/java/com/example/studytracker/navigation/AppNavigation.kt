package com.example.studytracker.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.studytracker.screens.AddTopicScreen
import com.example.studytracker.screens.HomeScreen
import com.example.studytracker.screens.TopicDetailsScreen
import com.example.studytracker.viewmodel.TopicViewModel

@Composable
fun AppNavigation(
    viewModel: TopicViewModel = viewModel(),
) {
    val backStack = rememberNavBackStack(AppDestination.Home)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<AppDestination.Home> {
                HomeScreen(
                    topics = viewModel.topics,
                    onAddClick = {
                        backStack.add(AppDestination.AddTopic)
                    },
                    onTopicClick = { topicId ->
                        backStack.add(AppDestination.TopicDetails(topicId))
                    },
                )
            }

            entry<AppDestination.AddTopic> {
                AddTopicScreen(
                    onSave = { title, note ->
                        viewModel.addTopic(title, note)
                        backStack.removeLastOrNull()
                    },
                    onBack = {
                        backStack.removeLastOrNull()
                    },
                )
            }

            entry<AppDestination.TopicDetails> { key ->
                val topic = viewModel.getTopic(key.topicId)
                TopicDetailsScreen(
                    topic = topic,
                    onToggleDone = {
                        viewModel.toggleTopicDone(key.topicId)
                    },
                    onDeleteTopic = {
                        viewModel.deleteTopic(key.topicId)
                        backStack.removeLastOrNull()
                    },
                    onBack = {
                        backStack.removeLastOrNull()
                    },
                )
            }
        },
    )
}
