package com.example.project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.project.data.WorkerRepository
import com.example.project.ui.AdminScreen
import com.example.project.ui.BookingScreen
import com.example.project.ui.LoginScreen
import com.example.project.ui.RegistrationScreen
import com.example.project.ui.WorkerDetailScreen
import com.example.project.ui.WorkerListScreen
import com.example.project.ui.theme.ProjectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjectTheme {
                MainNavigation()
            }
        }
    }
}

@Composable
fun MainNavigation() {
    val navController = rememberNavController()
    val repository = remember { WorkerRepository() }
    
    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onLoginSuccess = { isWorker ->
                    if (isWorker) {
                        navController.navigate("worker_list") // Simplified
                    } else {
                        navController.navigate("worker_list") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                },
                onRegisterClick = {
                    navController.navigate("registration")
                },
                onAdminClick = {
                    navController.navigate("admin")
                }
            )
        }
        composable("registration") {
            RegistrationScreen(
                onRegistrationSuccess = {
                    navController.navigate("worker_list") {
                        popUpTo("registration") { inclusive = true }
                    }
                },
                onBackClick = { navController.popBackStack() }
            )
        }
        composable("worker_list") {
            WorkerListScreen(
                workers = repository.getAllWorkers(),
                onWorkerClick = { worker ->
                    navController.navigate("worker_detail/${worker.id}")
                }
            )
        }
        composable("worker_detail/{workerId}") { backStackEntry ->
            val workerId = backStackEntry.arguments?.getString("workerId")
            repository.getWorkerById(workerId ?: "")?.let { worker ->
                WorkerDetailScreen(
                    worker = worker,
                    onBackClick = { navController.popBackStack() },
                    onBookClick = {
                        navController.navigate("booking/${worker.id}")
                    }
                )
            }
        }
        composable("booking/{workerId}") { backStackEntry ->
            val workerId = backStackEntry.arguments?.getString("workerId")
            repository.getWorkerById(workerId ?: "")?.let { worker ->
                BookingScreen(
                    worker = worker,
                    onBackClick = { navController.popBackStack() },
                    onBookingConfirmed = {
                        navController.popBackStack("worker_list", inclusive = false)
                    }
                )
            }
        }
        composable("admin") {
            AdminScreen(onBackClick = { navController.popBackStack() })
        }
    }
}
