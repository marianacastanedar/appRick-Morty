package com.example.rickandmorty.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navigation
import com.example.rickandmorty.data.datastore.UserPreferences
import com.example.rickandmorty.ui.characterdetail.CharacterDetail
import com.example.rickandmorty.ui.characterdetail.CharacterDetailScreen
import com.example.rickandmorty.ui.characters.CharactersList
import com.example.rickandmorty.ui.characters.CharactersScreen
import com.example.rickandmorty.ui.locationdetail.LocationDetail
import com.example.rickandmorty.ui.locationdetail.LocationDetailScreen
import com.example.rickandmorty.ui.locations.LocationsList
import com.example.rickandmorty.ui.locations.LocationsScreen
import com.example.rickandmorty.ui.login.Login
import com.example.rickandmorty.ui.login.LoginScreen
import com.example.rickandmorty.ui.profile.ProfileRoute
import com.example.rickandmorty.ui.profile.ProfileScreen
import kotlinx.serialization.Serializable

@Serializable
object CharactersGraph

@Serializable
object LocationsGraph

@Serializable
object MainGraph

data class BottomNavItem(
    val route: Any,
    val title: String,
    val icon: ImageVector
)

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val userPreferences = UserPreferences(context)
    val userName by userPreferences.userName.collectAsStateWithLifecycle(initialValue = null)

    LaunchedEffect(userName) {
        if (userName != null) {
            navController.navigate(MainGraph) {
                popUpTo(Login) { inclusive = true }
            }
        }
    }

    NavHost(
        navController = navController,
        startDestination = if (userName != null) MainGraph else Login,
        modifier = modifier
    ) {
        composable<Login> {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(MainGraph) {
                        popUpTo(Login) { inclusive = true }
                    }
                }
            )
        }

        composable<MainGraph> {
            MainAppScreen()
        }
    }
}

@Composable
fun MainAppScreen() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val bottomNavItems = listOf(
        BottomNavItem(
            route = CharactersGraph,
            title = "Characters",
            icon = Icons.Filled.Person
        ),
        BottomNavItem(
            route = LocationsGraph,
            title = "Locations",
            icon = Icons.Filled.LocationOn
        ),
        BottomNavItem(
            route = ProfileRoute,
            title = "Profile",
            icon = Icons.Filled.AccountCircle
        )
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                bottomNavItems.forEach { item ->
                    NavigationBarItem(
                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.title
                            )
                        },
                        label = { Text(item.title) },
                        selected = currentDestination?.hierarchy?.any {
                            when (item.route) {
                                CharactersGraph -> it.route?.contains("CharactersGraph") == true
                                LocationsGraph -> it.route?.contains("LocationsGraph") == true
                                ProfileRoute -> it.route?.contains("ProfileRoute") == true
                                else -> false
                            }
                        } == true,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = CharactersGraph,
            modifier = Modifier.padding(innerPadding)
        ) {
            navigation<CharactersGraph>(
                startDestination = CharactersList
            ) {
                composable<CharactersList> {
                    CharactersScreen(
                        onCharacterClick = { characterId ->
                            navController.navigate(
                                CharacterDetail(characterId = characterId)
                            )
                        }
                    )
                }

                composable<CharacterDetail> {
                    CharacterDetailScreen(
                        onNavigateBack = { navController.popBackStack() }
                    )
                }
            }

            navigation<LocationsGraph>(
                startDestination = LocationsList
            ) {
                composable<LocationsList> {
                    LocationsScreen(
                        onLocationClick = { locationId ->
                            navController.navigate(
                                LocationDetail(locationId = locationId)
                            )
                        }
                    )
                }

                composable<LocationDetail> {
                    LocationDetailScreen(
                        onNavigateBack = { navController.popBackStack() }
                    )
                }
            }

            composable<ProfileRoute> {
                ProfileScreen(
                    onLogout = {
                        navController.navigate(Login) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}
