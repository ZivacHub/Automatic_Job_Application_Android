package com.example.poslovi.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.poslovi.model.sampleJobs
import com.example.poslovi.screens.JobDetailsScreen
import com.example.poslovi.screens.JobListScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "jobList",
        modifier = modifier
    ) {
        composable("jobList") {
            JobListScreen(
                jobs = sampleJobs,
                onOpenDetails = { job ->
                    navController.navigate("jobDetails/${job.id}") { launchSingleTop = true }
                }
            )
        }
        composable("jobDetails/{jobId}") { entry ->
            val jobId = entry.arguments?.getString("jobId")?.toInt()
            val job = sampleJobs.first { it.id == jobId }
            JobDetailsScreen(
                job = job,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
