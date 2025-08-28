package com.example.enishopcomposecorrection.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.enishopcomposecorrection.EniShopAdd
import com.example.enishopcomposecorrection.bo.Article
import com.example.enishopcomposecorrection.ui.common.FormRowSurface
import com.example.enishopcomposecorrection.ui.common.TopBar
import com.example.enishopcomposecorrection.vm.ArticleListViewModel


// Création du composant affichant un article
@Composable
fun ArticleItem(
    modifier: Modifier = Modifier,
    article: Article = Article(),
    onClickOnArticleItem: (Long) -> Unit
) {
    FormRowSurface(
        modifier = modifier.clickable {
        onClickOnArticleItem(article.id)
    })
    {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Appel asynchrone pour récupération de l'image via l'api fakestore
            AsyncImage(
                model = article.urlImage,
                contentDescription = article.urlImage,
                modifier = Modifier
                    .size(80.dp)
                    .border(1.5.dp, MaterialTheme.colorScheme.tertiary, CircleShape)
                    .padding(8.dp)
            )
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    modifier = Modifier.padding(horizontal = 8.dp),
                    text = article.name,
                    fontSize = 16.sp,
                    textAlign = TextAlign.Justify,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2,
                    //softWrap = false,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${article.price} €"
                )
            }
        }
    }
}


// Composant générant la liste à partir de l'ensemble des articles
@Composable
fun ArticleList(
    // Injection du Modifier et d'une liste d'articles
    articleList: List<Article>,
    onClickOnArticleItem: (Long) -> Unit,
    modifier: Modifier = Modifier,

) {
    // Création d'une liste verticale avec un chargement lazy (au fur et à mesure du scroll)
    LazyVerticalGrid(
        columns = GridCells.Fixed(2)
    ) {
        //Le contenu est affiché à partir de la liste injectée et via la méthode items()
        items(articleList) {
            ArticleItem(
                article = it,
                modifier = Modifier,
                onClickOnArticleItem = onClickOnArticleItem
            )
        }
    }
}

// Ajout du composant d'affichage du filtre horizontal des catégories

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryFilterChip(
    modifier: Modifier = Modifier,
    // Injection de la liste de Catégories
    categories: List<String>,
    // Injectiond de la catégorie à sélectionner
    selectedCategory: String,
    //Injection de la foncion lambda pour l'action click sur le menu.
    onCategoryClick: (String) -> Unit
) {
    // Le composant à utiliser est le LazyRow pour le défilement horizontal
    LazyRow {
        items(categories) { category ->

            // Les FilterChip représente chaque bouton de la liste horizontale
            FilterChip(
                modifier = modifier.padding(4.dp),
                selected = category == selectedCategory,
                onClick = {
                    if (category == selectedCategory) {
                        onCategoryClick("")
                    } else {
                        onCategoryClick(category)
                    }
                },
                label = {
                    Text(text = category.replaceFirstChar { it.uppercase() })
                },

                // Ajout d'un validTick si le chip est effectivement sélectionné
                leadingIcon = if (category == selectedCategory) {
                    {
                        Icon(
                            imageVector = Icons.Default.Done,
                            contentDescription = "Done icon"
                        )
                    }
                } else {
                    null
                }
            )
        }
    }
}

@Composable
fun ArticleListScreen(

    // Ajout des 2 paramètres pour la navigation
    onClickOnArticleItem: (Long) -> Unit,
    navController: NavHostController,

    // Paramètres de gestion du toggle DarkThème dans le menu
    isDarkThemeActivated: Boolean,
    onDarkThemeToggle: (Boolean) -> Unit,

    modifier: Modifier = Modifier,
    articleListViewModel: ArticleListViewModel = viewModel(
        factory = ArticleListViewModel.Factory
    ),

) {

    val articles by articleListViewModel.articles.collectAsState()
    val categories by articleListViewModel.categories.collectAsState()
    var selectedCategory by rememberSaveable {
        mutableStateOf("")
    }

    val filteredArticles = if (selectedCategory != "") {
        articles.filter {
            it.category == selectedCategory
        }
    } else {
        articles
    }

    Scaffold(
        // Injection du navController dans la TopBar pour intéragir avec la navigation depuis ce composant
        topBar = { TopBar(
            navController,
            isDarkThemeActivated = isDarkThemeActivated,
            onDarkThemeToggle = onDarkThemeToggle
        ) },
        // on ajoute ici le floatingButton dans le scaffold de l'écran
        floatingActionButton = { ArticleListFAB(navController = navController)}
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
        ) {
            Column {

                CategoryFilterChip(
                    categories = categories,
                    selectedCategory = selectedCategory,
                    onCategoryClick = {
                        selectedCategory = it
                    }
                )
                ArticleList(
                    articleList = filteredArticles,
                    modifier = Modifier,
                    onClickOnArticleItem = onClickOnArticleItem
                )
            }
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