@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.studytracker.components

import android.content.res.Configuration
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.example.studytracker.ui.theme.StudyTrackerTheme

@Composable
fun AddTopicTopBar(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    CenterAlignedTopAppBar(
        modifier = modifier,
        title = {
            Text(
                text = "Add New Topic",
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
            )
        },
        navigationIcon = {
            TextButton(
                onClick = onBack,
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = "Back",
                    color = MaterialTheme.colorScheme.onSurface,
                )
            }
        },
    )
}

@Composable
fun HomeTopBar(
    modifier: Modifier = Modifier,
) {
    CenterAlignedTopAppBar(
        modifier = modifier,
        title = {
            Text(
                text = "Study Tracker",
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
            )
        },
    )
}

@Preview(showBackground = true, name = "Home TopBar Light")
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES, name = "Home TopBar Dark")
@Composable
private fun HomeTopBarPreview() {
    StudyTrackerTheme {
        HomeTopBar()
    }
}

@Preview(showBackground = true, name = "Add Topic TopBar Light")
@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES, name = "Add Topic TopBar Dark")
@Composable
private fun AddTopicTopBarPreview() {
    StudyTrackerTheme {
        AddTopicTopBar(onBack = {})
    }
}
