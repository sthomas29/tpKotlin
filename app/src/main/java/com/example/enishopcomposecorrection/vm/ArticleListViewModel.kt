package com.example.enishopcomposecorrection.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.enishopcomposecorrection.bo.Article
import com.example.enishopcomposecorrection.com.example.enishopcomposecorrection.db.AppDatabase
import com.example.enishopcomposecorrection.repository.ArticleRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ArticleListViewModel(articleRepository: ArticleRepository) : ViewModel(){

    // Définition des attributs internes modifiables du ViewModel
    private val _categories = MutableStateFlow<List<String>>(emptyList())
    val categories: StateFlow<List<String>>
        get() = _categories

    private val _articles = MutableStateFlow<List<Article>>(emptyList())
    val articles: StateFlow<List<Article>>
        get() = _articles

    // Bloc d'initialisation exécuté à l'instanciation du ViewModel
    init {
        _categories.value = listOf("electronics", "jewelery", "men's clothing", "women's clothing")

        // Utilisation du repository injecté
        _articles.value = articleRepository.getAllArticles()
    }

    // Bloc static
    companion object {
        // Création via une fonction anonyme de la factory permettant l'instanciation du ViewModel
        val Factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {

            // Fonction permettant de créer effectivement le ViewModel.
            // @suppress permet de lever le possible warning en cas d'erreur de cast sur la classe <T>
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(
                // On injecte le type de classe de type T (hérite de ViewModel)
                modelClass: Class<T>,
                // Android injecte une liste de paramètres pour la construction du ViewModel
                extras: CreationExtras
            ): T {
                // On va ici récupérer via les extras, l'objet 'application'
                val application =
                    checkNotNull(extras[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY])

                //On retourne bien une instance de la classe ArticleListViewModel avec une injection
                // de ArticleRepository().
                return ArticleListViewModel(
                    ArticleRepository(AppDatabase.getInstance(application.applicationContext).articleDAO())
                ) as T
            }
        }
    }


}