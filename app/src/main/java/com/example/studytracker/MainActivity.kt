package com.example.studytracker


import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.studytracker.ui.theme.StudyTrackerTheme

data class Topic(val title: String, val isDone: Boolean, val description: String)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            StudyTrackerTheme {

                // TODO Must remove the following condition and rely on the NavHost (Navigation Components 3)
                var showAddScreen by remember {
                    mutableStateOf(false)
                }

                if (showAddScreen) {

                    AddTopicScreen(
                        onSave = { title, note ->
                            // TODO search about Log.d to print anything at the logCat instead using the Println
                            Log.d(
                                "This is a Test Tag",
                                "this is the title $title and this is the note $note"
                            )
                            showAddScreen = false
                        },
                        onBack = {
                            showAddScreen = false
                        }
                    )

                } else {

                    StudyTrackerScreen(
                        onAddClick = {
                            showAddScreen = true
                        }
                    )

                }

            }

        }

    }

}

@Composable
fun TopicCard(topic: Topic) {

    Card(

        modifier = Modifier.fillMaxWidth(),

        colors = CardDefaults.cardColors(

            containerColor = Color.Cyan

        )

    ) {

        Column(

            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)

        ) {

            Text(

                text = topic.title,

                fontSize = 20.sp,

                fontWeight = FontWeight.Bold

            )

            Spacer(

                modifier = Modifier.height(8.dp)

            )

            Text(

                text = if (topic.isDone) "Done" else "Not Done",

                color = Color(0xFF2E7D32),

                fontSize = 14.sp,

                fontWeight = FontWeight.Bold

            )

            Spacer(

                modifier = Modifier.height(8.dp)

            )

            Text(

                text = topic.description,

                fontSize = 14.sp,

                color = Color.Gray

            )

        }

    }

}

@Composable
fun StudyTrackerScreen(onAddClick: () -> Unit) {

    Scaffold(

        modifier = Modifier.fillMaxSize(),

        floatingActionButton = {

            FloatingActionButton(

                onClick = onAddClick

            ) {

                Text(

                    text = "+",

                    fontSize = 24.sp

                )

            }

        }

    ) { innerPadding ->

        val topics = listOf(

            Topic(
                "Kotlin Basics",
                true,
                "Learn Kotlin variables and functions"
            ),

            Topic(
                "Jetpack Compose",
                false,
                "Learn how to build UI"
            ),

            Topic(
                "Kotlin OOP",
                true,
                "Learn classes and inheritance"
            ),

            Topic(
                "Android Development",
                true,
                "Learn Android development"
            ),

            Topic(
                "Functions in Kotlin",
                true,
                "Learn Kotlin functions"
            )

        )


        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)

        ) {

            Text(

                text = "Study Tracker",

                fontSize = 26.sp,

                fontWeight = FontWeight.Bold

            )

            Spacer(

                modifier = Modifier.height(16.dp)

            )


            LazyColumn(

                verticalArrangement = Arrangement.spacedBy(12.dp)

            ) {

                items(topics) { topic ->

                    TopicCard(topic = topic)

                }

            }

        }

    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTopicScreen(
    onSave: (String, String) -> Unit,
    onBack: () -> Unit
) {

    var title by remember {
        mutableStateOf("")
    }

    var note by remember {
        mutableStateOf("")
    }
// TODO After you have NavHos you must create a new file for each screen (Home + AddTopic)
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Add New Topic",
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                },
                navigationIcon = {
                    TextButton(
                        onClick = onBack
                    ) {
                        Icon(
                            // TODO (plz search about the `AutoMirrored` to know what it is?)
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                            contentDescription = "Back",
                            tint = Color.Black,
                        )

                        Text(
                            text = "Back",
                            color = Color.Black
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        // TODO Here you must use the Navigation Component to navigate between the screens instead of using if connection
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)

        ) {
            OutlinedTextField(
                value = title,

                onValueChange = {
                    title = it
                },

                label = {
                    Text("Enter topic title")
                },

                modifier = Modifier.fillMaxWidth()

            )

            Text(
                text = "Topic Note",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )

            OutlinedTextField(

                value = note,

                onValueChange = {
                    note = it
                },

                label = {
                    Text("Write a short note")
                },

                modifier = Modifier.fillMaxWidth(),

                minLines = 3

            )

            Button(

                onClick = {

                    if (title.isNotBlank()) {
                        onSave(title, note)
                    }

                },

                modifier = Modifier.fillMaxWidth()

            ) {

                Text("Save Topic")

            }

        }
    }
}