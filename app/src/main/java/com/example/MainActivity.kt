package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import androidx.room.Room
import com.example.data.AppDatabase
import com.example.data.ReminderRepository
import com.example.ui.screens.HomeScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodels.MainViewModel

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    
    val database = Room.databaseBuilder(
        applicationContext,
        AppDatabase::class.java, "reminders-db"
    ).build()
    
    val repository = ReminderRepository(database.reminderDao())
    val factory = MainViewModel.Factory(repository)
    val viewModel = ViewModelProvider(this, factory)[MainViewModel::class.java]

    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        HomeScreen(viewModel = viewModel)
      }
    }
  }
}
