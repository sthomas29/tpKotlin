package com.example.enishopcomposecorrection.ui.screen

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.enishopcomposecorrection.bo.Article
import com.example.enishopcomposecorrection.ui.common.FormRowSurface


// Cééation du composant affichant un article
@Composable
fun ArticleItem(article: Article = Article()) {
    FormRowSurface()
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
    modifier: Modifier = Modifier,
    articleList: List<Article>
) {
    // Création d'une liste verticale avec un chargement lazy (au fur et à mesure du scroll)
    LazyVerticalGrid(
        columns = GridCells.Fixed(2)
    ) {
        //Le contenu est affiché à partir de la liste injectée et via la méthode items()
        items(articleList) {
            ArticleItem(article = it)
        }
    }
}
