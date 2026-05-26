package ni.edu.uam.finduam.navigation


import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ni.edu.uam.finduam.screens.*
import ni.edu.uam.finduam.viewmodel.FindUamViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val viewModel: FindUamViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginScreen(navController)
        }

        composable("home") {
            HomeScreen(navController, viewModel)
        }

        composable("publish") {
            PublishScreen(navController, viewModel)
        }

        composable("profile") {
            ProfileScreen(navController, viewModel)
        }

        composable("detail/{objectId}") { backStackEntry ->
            val objectId = backStackEntry.arguments
                ?.getString("objectId")
                ?.toIntOrNull() ?: 0

            DetailScreen(navController, viewModel, objectId)
        }
    }
}