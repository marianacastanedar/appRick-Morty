package com.example.rickandmorty.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.rickandmorty.ui.login.Login
import com.example.rickandmorty.ui.login.LoginScreen
import com.example.rickandmorty.ui.characters.Characters
import com.example.rickandmorty.ui.characters.CharactersScreen
import com.example.rickandmorty.ui.characterdetail.CharacterDetail
import com.example.rickandmorty.ui.characterdetail.CharacterDetailScreen

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Login,
        modifier = modifier
    ) {
        composable<Login> {
            LoginScreen(
                onStartClick = {
                    navController.navigate(Characters) {
                        popUpTo<Login> {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable<Characters> {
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