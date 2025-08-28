package com.example.enishopcomposecorrection.ui.screen

import android.content.Intent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.enishopcompose.utils.DateConverter
import com.example.enishopcomposecorrection.bo.Article
import com.example.enishopcomposecorrection.ui.common.TopBar
import com.example.enishopcomposecorrection.vm.ArticleDetailViewModel
import java.text.NumberFormat
import java.util.Locale

// Composant d'affichage principal
@Composable
fun ArticleDetailScreen(
    /* Suppression de l'article injecté ici pour le récupérer via le viewModel avec
       la méthode LaunchedEffet() */
    // article: Article,

    // Paramètre idArticle pour récupération dans le ArticleDetaiViewModel
    articleId: Long,

    // On injecte le paramètres de navigation
    navController: NavHostController,

    // Paramètres de gestion du toggle DarkThème dans le menu
    isDarkThemeActivated: Boolean,
    onDarkThemeToggle: (Boolean) -> Unit,

    // Injection de dépendances (Modifier) pour paramétrage visuel du composant
    modifier: Modifier = Modifier,

            // Injection ViewModel en utilisant la Factory qui fourni l'instance
    articleDetailViewModel: ArticleDetailViewModel = viewModel(factory = ArticleDetailViewModel.Factory)

) {

    // Méthode permettant d'initialiser l'article dans le viewModel via la méthode init
    LaunchedEffect(Unit) {
        articleDetailViewModel.initArticle(articleId)
    }

    //Récupération de l'article via le viewModel afin de maintenir le fonctionnement
    val article by articleDetailViewModel.article.collectAsState()


    // Création de l'écran et ajout de la topbar
    Scaffold(
        // Injection du navController dans la TopBar pour intéragir avec la navigation depuis ce composant
        topBar = { TopBar(
            navController = navController,
            isDarkThemeActivated = isDarkThemeActivated,
            onDarkThemeToggle = onDarkThemeToggle
        ) }
    ) {
        // Définition des paramètres d'affichage
        Column(
            modifier = modifier.padding(it)
        ) {
            // Imbrication du conposant d'affichage de l'article dans la page
            ArticleDetail(article = article)
        }
    }
}

// Définition du composant d'affichage des détails de l'article
@Composable
fun ArticleDetail(
    // Injection des dépendances
    article: Article,
    modifier: Modifier = Modifier,
) {

    // Récupération du contexte courant
    val context = LocalContext.current

    // Définition de l'affichage du composant enfant dans le parent : 1 seule colonne
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Définition de tous les éléments qui concernent l'affichage

        // Nom de l'article
        Text(
            text = article.name,
            style = MaterialTheme.typography.titleMedium,
            fontSize = 30.sp,
            modifier = Modifier
                .padding(16.dp)
                .clickable {
                    Intent(
                        Intent.ACTION_VIEW,
                        //Uri.parse("https://www.google.fr/search?q=eni+shop+${article.name}")
                        "https://www.google.fr/search?q=eni+shop+${article.name}".toUri()
                    ).also {
                        context.startActivity(it)
                    }
                },
            textAlign = TextAlign.Justify,
            lineHeight = 1.em
        )

        // Définition d'un emplacement pour affichage de l'image
        Surface(
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            //Ajout de l'image de l'article récupérée sur l'api.
            AsyncImage(
                model = article.urlImage, contentDescription = null,
                modifier = Modifier.size(200.dp)
            )
        }

        // Description de l'article
        Text(
            text = article.description,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(16.dp),
            textAlign = TextAlign.Justify
        )
        // Ajout d'un espace blanc
        Spacer(modifier = Modifier.height(16.dp))

        // Création d'une ligne avec 2 éléments (donc 2 colonnes)
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // 1er élément, lui-même une colonne
            Column {
                Text(text = "Prix 1 : ${String.format(Locale.FRANCE, "%.2f", article.price)} €")

                // Utilisation du NumberFormat() pour l'affichage de la monnaie selon la Locale fournie.
                val formatter = NumberFormat.getCurrencyInstance(Locale.FRANCE)
                val price = formatter.format(article.price)
                Text(text = "Prix2 : $price") // Plus besoin d'ajouter le symbole, il est géré par getCurrenyInstance et la Locale du formatter
            }
            // 2ème colonne
            Text(text = "Date de sortie : ${DateConverter.convertDateToSimpleString(article.date)}")
        }

        //Dernière ligne contenant la checkbox pour ajout dans les 'Favoris'
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(8.dp)
        ) {
            Checkbox(checked = true, onCheckedChange = {})
            Text("Favoris ?")
        }
    }
}