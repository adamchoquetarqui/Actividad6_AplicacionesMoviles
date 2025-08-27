package com.example.buscadordelibros

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.buscadordelibros.ui.BookViewModel
import com.example.buscadordelibros.ui.navigation.BookNavigation
import com.example.buscadordelibros.ui.theme.BuscadorDeLibrosTheme

class MainActivity : ComponentActivity() {
    
    private val viewModel: BookViewModel by viewModels {
        viewModelFactory {
            initializer {
                BookViewModel()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BuscadorDeLibrosTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BookNavigation(viewModel = viewModel)
                }
            }
        }
    }
}