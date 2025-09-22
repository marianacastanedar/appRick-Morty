package com.example.rickandmorty.ui.characters

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable
import com.example.rickandmorty.navigation.CharactersGraph
import com.example.rickandmorty.ui.characterdetail.CharacterDetailScreen

// Character routes
@Serializable
object CharactersList

@Serializable
data class CharacterDetail(val characterId: Int)

fun NavGraphBuilder.charactersGraph(navController: NavHostController) {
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

        composable<CharacterDetail> { backStackEntry ->
            val destination = backStackEntry.toRoute<CharacterDetail>()
            CharacterDetailScreen(
                characterId = destination.characterId,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}