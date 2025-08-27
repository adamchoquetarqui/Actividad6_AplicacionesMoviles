package com.example.buscadordelibros.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.buscadordelibros.data.Book
import com.example.buscadordelibros.ui.BookViewModel
import com.example.buscadordelibros.ui.screens.BookDetailScreen
import com.example.buscadordelibros.ui.screens.FavoritesScreen
import com.example.buscadordelibros.ui.screens.SearchScreen
import com.example.buscadordelibros.ui.screens.WelcomeScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle

sealed class Screen(val route: String, val title: String, val icon: @Composable () -> Unit) {
    object Welcome : Screen("welcome", "Bienvenida", { Icons.Default.Search })
    object Search : Screen("search", "Buscar", { Icons.Default.Search })
    object Favorites : Screen("favorites", "Favoritos", { Icons.Default.Favorite })
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookNavigation(
    viewModel: BookViewModel,
    navController: NavHostController = rememberNavController()
) {
    val selectedItem = remember { mutableStateOf(0) }
    val items = listOf(Screen.Search, Screen.Favorites)

    NavHost(
        navController = navController,
        startDestination = Screen.Welcome.route
    ) {
        // Pantalla de bienvenida institucional
        composable(Screen.Welcome.route) {
            WelcomeScreen(
                onContinueClick = {
                    navController.navigate(Screen.Search.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                }
            )
        }

        // Pantalla principal con navegación inferior
        composable(Screen.Search.route) {
            Scaffold(
                bottomBar = {
                    NavigationBar {
                        items.forEachIndexed { index, item ->
                            NavigationBarItem(
                                icon = { item.icon() },
                                label = { Text(item.title) },
                                selected = selectedItem.value == index,
                                onClick = {
                                    selectedItem.value = index
                                    when (item) {
                                        Screen.Search -> navController.navigate(Screen.Search.route) {
                                            popUpTo(navController.graph.startDestinationId) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                        Screen.Favorites -> navController.navigate(Screen.Favorites.route) {
                                            popUpTo(navController.graph.startDestinationId) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                        Screen.Welcome -> {
                                            // No hacer nada, Welcome no está en la navegación inferior
                                        }
                                    }
                                }
                            )
                        }
                    }
                }
            ) { paddingValues ->
                SearchScreen(
                    viewModel = viewModel,
                    onBookClick = { book ->
                        navController.navigate("book_detail/${book.id}")
                    },
                    modifier = Modifier.padding(paddingValues)
                )
            }
        }
        
        composable(Screen.Favorites.route) {
            Scaffold(
                bottomBar = {
                    NavigationBar {
                        items.forEachIndexed { index, item ->
                            NavigationBarItem(
                                icon = { item.icon() },
                                label = { Text(item.title) },
                                selected = selectedItem.value == index,
                                onClick = {
                                    selectedItem.value = index
                                    when (item) {
                                        Screen.Search -> navController.navigate(Screen.Search.route) {
                                            popUpTo(navController.graph.startDestinationId) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                        Screen.Favorites -> navController.navigate(Screen.Favorites.route) {
                                            popUpTo(navController.graph.startDestinationId) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                        Screen.Welcome -> {
                                            // No hacer nada, Welcome no está en la navegación inferior
                                        }
                                    }
                                }
                            )
                        }
                    }
                }
            ) { paddingValues ->
                FavoritesScreen(
                    viewModel = viewModel,
                    onBookClick = { book ->
                        navController.navigate("book_detail/${book.id}")
                    },
                    modifier = Modifier.padding(paddingValues)
                )
            }
        }
        
        composable("book_detail/{bookId}") { backStackEntry ->
            val bookId = backStackEntry.arguments?.getString("bookId")
            val books by viewModel.books.collectAsStateWithLifecycle()
            val favoriteBooks by viewModel.favoriteBooks.collectAsStateWithLifecycle()
            
            val book = books.find { it.id == bookId } 
                ?: favoriteBooks.find { it.id == bookId }
            
            book?.let { bookData ->
                BookDetailScreen(
                    book = bookData,
                    viewModel = viewModel,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}
