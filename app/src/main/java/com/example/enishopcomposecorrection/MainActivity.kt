package com.example.enishopcomposecorrection

import ArticleFormScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.enishopcomposecorrection.service.DataStoreManager
import com.example.enishopcomposecorrection.ui.common.TopBar
import com.example.enishopcomposecorrection.ui.screen.ArticleDetailScreen
import com.example.enishopcomposecorrection.ui.screen.ArticleListScreen
import com.example.enishopcomposecorrection.ui.theme.EniShopComposeCorrectionTheme
import kotlinx.coroutines.launch

private const val TAG = "MainActivity"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            // Définition de la variable mutableState pour le Light thème par défaut
            var isDarkThemeActivated by rememberSaveable { mutableStateOf(false) }

            // Définition d'un navController global transmis à tous les écrans
            val navController = rememberNavController()

            // Récupération du thème en cours
            val currentColorScheme =
                if (isDarkThemeActivated) darkColorScheme() else lightColorScheme()

            // Définition d'un scope pour l'exécution des méthodes 'suspend'
            val scope = rememberCoroutineScope()

            // Récupération du contexte courant pour
            val context = LocalContext.current

            // Lancement asynchrone de la récupération des données provenant du DataStoreManager
            LaunchedEffect(Unit) {
                DataStoreManager.isDarkThemeActivated(context).collect { saved ->
                    isDarkThemeActivated = saved
                }
            }
            Scaffold(
                /* Déplacement de la Topbar dans le composant principal et éviter la redondance
                   dans tous les écrans
                 */
                topBar = {
                    /*  ToggleableState.On applique le currentColorScheme spécifiquement ici
                        à la topbar car le thème global ne lui ai pas appliqué par défaut.
                    */
                    MaterialTheme(colorScheme = currentColorScheme) {
                        TopBar(
                            navController = navController,
                            isDarkThemeActivated = isDarkThemeActivated,
                            /*  Remplacement lambda par l'exécution de la méthode du DataStoreManager
                                pour stocker les valeur dans le context de l'utilisateur
                            */
                            //onDarkThemeToggle = { isDarkThemeActivated = it },
                            onDarkThemeToggle = { activated ->
                                scope.launch {
                                    DataStoreManager.setDarkThemeActivated(context, activated)
                                }
                            },
                            colorScheme = currentColorScheme,
                        )
                    }
                },
                // FloatingActionButton uniquement sur l'écran principal
                floatingActionButton = {
                    val navBackStackEntry by navController.currentBackStackEntryAsState()
                    val currentRoute = navBackStackEntry?.destination?.route
                    // Teste la route pour ne l'afficher que si on est sur l'ArticleList
                    if (currentRoute == EniShopHome.route) {
                        ArticleListFAB(navController)
                    }
                },
            ) {
                // Redéfinition de la structure pour en simplifier la lecture
                    innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                )
                {
                    EniShopComposeCorrectionTheme(
                        darkTheme = isDarkThemeActivated,
                    ) {

                        // Définition d'une surface prenant tout l'écran possible
                        Surface(
                            modifier = Modifier.fillMaxSize(),
                            // color = MaterialTheme.colorScheme.background
                        ) {
                            // Appel du composant englobant le système de navigation.
                            // On pourrait même supprimer un niveau et appeler EniShopNavHost()
                            EniShopApp(
                                navController = navController,
                                isDarkThemeActivated = isDarkThemeActivated,
                                onDarkThemeToggle = { isActivated: Boolean -> false }
                            )
                        }
                    }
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
    navController: NavHostController,
    isDarkThemeActivated: Boolean,
    onDarkThemeToggle: (Boolean) -> Unit
) {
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

/*  Création du FloatingActionButton
    Contient 3 éléments à minima :
        - L'évènement click pour déterminer l'action à réaliser
        - La forme  (shape)
        - L'icone à utiliser
* */
@Composable
fun ArticleListFAB(navController: NavHostController) {

    FloatingActionButton(
        onClick = {
            navController.navigate(EniShopAdd.route) {
                launchSingleTop = true
            }
        },
        shape = CircleShape
    ) {
        Image(
            imageVector = Icons.Default.Add,
            contentDescription = "Add article",
            modifier = Modifier.size(50.dp)
        )
    }
}
