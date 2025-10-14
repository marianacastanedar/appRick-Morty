/*package com.example.rickandmorty.ui.locations

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable
import com.example.rickandmorty.navigation.LocationsGraph
import com.example.rickandmorty.ui.locationdetail.LocationDetail
import com.example.rickandmorty.ui.locationdetail.LocationDetailScreen

fun NavGraphBuilder.locationsGraph(navController: NavHostController) {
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

        composable<LocationDetail> { backStackEntry ->
            val destination = backStackEntry.toRoute<LocationDetail>()
            LocationDetailScreen(
                locationId = destination.locationId,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
*/