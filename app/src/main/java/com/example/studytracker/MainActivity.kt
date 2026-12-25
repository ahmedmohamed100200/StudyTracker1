package com.example.studytracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.studytracker.screens.AddTopicScreen
import com.example.studytracker.screens.HomeScreen
import com.example.studytracker.screens.TopicDetailsScreen
import com.example.studytracker.ui.theme.StudyTrackerTheme
import com.example.studytracker.viewmodel.TopicViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudyTrackerTheme {
                val topicViewModel: TopicViewModel = viewModel()
                val topics by topicViewModel.topics.collectAsStateWithLifecycle()

                var selectedTopicId by remember {
                    mutableStateOf<String?>(null)
                }

                var showAddScreen by remember {
                    mutableStateOf(value = false)
                }

                if (selectedTopicId != null) {
                    val topic = topicViewModel.getTopicById(selectedTopicId!!)
                    TopicDetailsScreen(
                        topic = topic,
                        onToggleDone = { topicToToggle ->
                            topicViewModel.toggleTopicDone(topicToToggle)
                        },
                        onDeleteTopic = { topicToDelete ->
                            topicViewModel.deleteTopic(topicToDelete)
                            selectedTopicId = null
                        },
                        onBack = {
                            selectedTopicId = null
                        },
                    )
                } else if (showAddScreen) {
                    AddTopicScreen(
                        onSave = { title, note ->
                            topicViewModel.addTopic(title, note)
                            showAddScreen = false
                        },
                        onBack = {
                            showAddScreen = false
                        },
                    )
                } else {
                    HomeScreen(
                        topics = topics,
                        onAddClick = {
                            showAddScreen = true
                        },
                        onTopicClick = { topicId ->
                            selectedTopicId = topicId
                        },
                    )
                }
            }
        }
    }
}
