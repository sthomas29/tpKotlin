package com.example.enishopcomposecorrection

import ArticleFormScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.enishopcomposecorrection.ui.screen.ArticleDetailScreen
import com.example.enishopcomposecorrection.ui.screen.ArticleListScreen
import com.example.enishopcomposecorrection.ui.theme.EniShopComposeCorrectionTheme

private const val TAG = "MainActivity"
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            // Définition de la variable mutableSate pour le Light thème par défaut
            var isDarkThemeActivated by rememberSaveable {
                mutableStateOf(false)
            }

            EniShopComposeCorrectionTheme (darkTheme = isDarkThemeActivated) {

                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // On appelle le composant app qui utilise donc désormais la page 'Catalogue'
                    // en page par défaut.
                    EniShopApp(
                        isDarkThemeActivated = isDarkThemeActivated,
                        onDarkThemeToggle = { isActivated: Boolean -> false }
                    )
                }
            }
        }
    }
}

// Création du composant qui instancie le routage en s'appuyant sur les routes définies
// dans EniShopNavHost
@Composable
fun EniShopApp(
    modifier: Modifier = Modifier,
    isDarkThemeActivated: Boolean,
    onDarkThemeToggle: (Boolean) -> Unit
               ) {

    val navController = rememberNavController()
    EniShopNavHost(
        navController = navController,
        isDarkThemeActivated = isDarkThemeActivated,
        onDarkThemeToggle = onDarkThemeToggle
    )
}

// Composant principal de navigation
@Composable
fun EniShopNavHost(

    // injection du navController pour permettre ici la navigation entre les pages
    navController: NavHostController,

    // Paramètres de gestion du toggle DarkThème dans le menu
    isDarkThemeActivated: Boolean,
    onDarkThemeToggle: (Boolean) -> Unit,

    modifier: Modifier = Modifier,

) {

    // Conteneur de la navigation, affiche les pages en fonction des routes passées en argument
    NavHost(
        navController = navController,
        startDestination = EniShopHome.route,
        modifier = modifier

    ) {

        // Définition de la route vers la page d'accueil (soit la liste des articles)
        this.composable(
            route = EniShopHome.route,
        ) {
            ArticleListScreen(
                onClickOnArticleItem = {
                    navController.navigate("${EniShopDetail.route}/$it")
                },
                navController = navController,

                // Paramètres de gestion du toggle DarkThème dans le menu
                isDarkThemeActivated = isDarkThemeActivated,
                onDarkThemeToggle = onDarkThemeToggle
            )
        }

        // Définition de la route vers le formulaire d'ajout d'un article
        this.composable(EniShopAdd.route) {
            ArticleFormScreen(
                navController = navController,
                isDarkThemeActivated = isDarkThemeActivated,
                onDarkThemeToggle = onDarkThemeToggle
            )
        }

        // Définition de la route vers la page 'Détails' d'un article
        this.composable(
            route = EniShopDetail.routeWithArgs,
            arguments = EniShopDetail.arguments
        ) {
            val articleId = it.arguments?.getLong(EniShopDetail.articleDetailArg) ?: 0
            ArticleDetailScreen(
                articleId = articleId,
                navController = navController,
                isDarkThemeActivated = isDarkThemeActivated,
                onDarkThemeToggle = onDarkThemeToggle
            )
        }
    }
}
