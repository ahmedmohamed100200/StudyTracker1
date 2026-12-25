@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.studytracker.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight

@Composable
fun AddTopicTopBar(onBack: () -> Unit) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = "Add New Topic",
                fontWeight = FontWeight.Bold,
                color = Color.Black,
            )
        },
        navigationIcon = {
            TextButton(
                onClick = onBack,
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = "Back",
                    tint = Color.Black,
                )

                Text(
                    text = "Back",
                    color = Color.Black,
                )
            }
        },
    )
}

@Composable
fun HomeTopBar() {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = "Study Tracker",
                fontWeight = FontWeight.Bold,
                color = Color.Black,
            )
        },
    )
}

@Composable
fun TopicDetailsTopBar(
    onBack: () -> Unit,
    onDelete: (() -> Unit)? = null,
) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = "Topic Details",
                fontWeight = FontWeight.Bold,
                color = Color.Black,
            )
        },
        navigationIcon = {
            TextButton(
                onClick = onBack,
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                    contentDescription = "Back",
                    tint = Color.Black,
                )

                Text(
                    text = "Back",
                    color = Color.Black,
                )
            }
        },
        actions = {
            onDelete?.let { action ->
                IconButton(onClick = action) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete Topic",
                        tint = Color.Red,
                    )
                }
            }
        },
    )
}
