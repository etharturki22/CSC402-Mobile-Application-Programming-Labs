package com.example.studyplanner

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.studyplanner.ui.theme.StudyPlannerTheme

data class PlannerUiState(
    val greeting: String = "Hello, Ethar!",
    val totalTasks: Int = 7,
    val completedTasks: Int = 0,
    val tasks: List<String> = emptyList()
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onMarkTaskDone: () -> Unit,
    onTaskClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(uiState.greeting)
        Text("${uiState.completedTasks} of ${uiState.totalTasks} done")

        uiState.tasks.forEach { task ->
            Button(onClick = { onTaskClick(task) }) {
                Text(task)
            }
        }

        Button(
            onClick = onMarkTaskDone,
            enabled = uiState.completedTasks < uiState.totalTasks
        ) {
            Text("Mark one task done")
        }
    }
}

@Preview(showBackground = true, name = "Nothing done yet")
@Composable
private fun PlannerHomeNotStartedPreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                tasks = listOf("Read Chapter 5", "Review Compose", "Prepare Lab 5 report")
            ),
            onMarkTaskDone = {},
            onTaskClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Everything done")
@Composable
private fun PlannerHomeCompletedPreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                completedTasks = 7,
                tasks = listOf("Read Chapter 5", "Review Compose", "Prepare Lab 5 report")
            ),
            onMarkTaskDone = {},
            onTaskClick = {}
        )
    }
}

@Composable
fun PlannerHomeRoute(onTaskClick: (String) -> Unit) {
    var uiState by remember {
        mutableStateOf(
            PlannerUiState(
                tasks = listOf(
                    "Read Chapter 5",
                    "Review Compose",
                    "Prepare Lab 5 report",
                    "Practice navigation",
                    "Review Kotlin",
                    "Complete assignment",
                    "Check project"
                )
            )
        )
    }

    PlannerHomeScreen(
        uiState = uiState,
        onMarkTaskDone = {
            if (uiState.completedTasks < uiState.totalTasks) {
                uiState = uiState.copy(
                    completedTasks = uiState.completedTasks + 1
                )
            }
        },
        onTaskClick = onTaskClick
    )
}