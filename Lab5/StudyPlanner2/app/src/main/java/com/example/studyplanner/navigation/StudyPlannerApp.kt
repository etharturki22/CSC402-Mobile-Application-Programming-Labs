package com.example.studyplanner.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.toRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.studyplanner.PlannerHomeRoute
import com.example.studyplanner.TaskDetailRoute

@Composable
fun StudyPlannerApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = PlannerHome
    ) {
        composable<PlannerHome> {
            PlannerHomeRoute(
                onTaskClick = { title ->
                    navController.navigate(TaskDetail(title))
                }
            )
        }

        composable<TaskDetail> { backStackEntry ->
            val taskDetail = backStackEntry.toRoute<TaskDetail>()

            TaskDetailRoute(
                title = taskDetail.title,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
