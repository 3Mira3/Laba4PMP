package com.example.laba4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.laba4.data.database.AppDatabase
import com.example.laba4.data.repository.UniversityRepository
import com.example.laba4.navigation.NavGraph
import com.example.laba4.ui.theme.Laba4Theme
import com.example.laba4.ui.viewmodel.UniversitiesViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        // Ініціалізація бази даних та репозиторію
        val database = AppDatabase.getDatabase(this)
        val repository = UniversityRepository(database.universityDao())
        
        setContent {
            Laba4Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val viewModel: UniversitiesViewModel = viewModel(
                        factory = UniversitiesViewModel.provideFactory(repository)
                    )
                    
                    NavGraph(
                        navController = navController,
                        viewModel = viewModel,
                        repository = repository
                    )
                }
            }
        }
    }
}