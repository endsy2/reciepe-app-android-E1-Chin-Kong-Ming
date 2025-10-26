package com.example.recipefinderapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.recipefinderapp.data.remote.ApiMealResponse
import com.example.recipefinderapp.data.remote.ApiService
import com.example.recipefinderapp.ui.navigate.NavGraph
import com.example.recipefinderapp.ui.theme.RecipeFinderAppTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    // Inject ApiService via Hilt
    @Inject
    lateinit var apiService: ApiService

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            RecipeFinderAppTheme {
                val navController = rememberNavController()
                var recipes by remember { mutableStateOf<List<ApiMealResponse>>(emptyList()) }

                // Prefetch data asynchronously
                LaunchedEffect(Unit) {
                    recipes = withContext(Dispatchers.IO) {
                        try {
                            apiService.getMeals() // replace with your actual API call
                        } catch (e: Exception) {
                            emptyList()
                        }
                    }
                }

                NavGraphWrapper(navController)
            }
        }
    }
}

@Composable
fun NavGraphWrapper(navController: androidx.navigation.NavHostController) {
    Scaffold { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            NavGraph(
                navController = navController
            )
        }
    }
}

@Composable
fun Greeting(name: String) {
    Text(text = "Hello $name!")
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    RecipeFinderAppTheme {
        Greeting("Android")
    }
}
