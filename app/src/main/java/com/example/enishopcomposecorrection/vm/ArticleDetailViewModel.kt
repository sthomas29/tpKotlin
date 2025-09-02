package com.example.enishopcomposecorrection.vm

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.enishopcomposecorrection.bo.Article
import com.example.enishopcomposecorrection.com.example.enishopcomposecorrection.db.AppDatabase
import com.example.enishopcomposecorrection.dao.DaoType
import com.example.enishopcomposecorrection.dao.network.ArticleServiceAPI
import com.example.enishopcomposecorrection.repository.ArticleRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ArticleDetailViewModel(private val articleRepository: ArticleRepository) : ViewModel() {

    // attribut privé mutable
    private val _article = MutableStateFlow<Article>(Article())

    //attribut immutable visible de l'extérieur avec le get
    val article: StateFlow<Article>
        get() = _article

    private val _checkedFav = MutableStateFlow(false)
    val checkedFav: StateFlow<Boolean>
        get() = _checkedFav

    // Initiatialisation de l'article depuis le repository
    fun initArticle(id: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            val a = articleRepository.getArticle(id, DaoType.NETWORK)
            if (a != null) {
                _checkedFav.value = true
            }
            val currentArticle = articleRepository.getArticle(id, DaoType.NETWORK)
            if (currentArticle != null) {
                _article.value = currentArticle
            }
            Log.d("VM", "Article reçu a : ${a}")
            Log.d("VM", "Article reçu current : ${currentArticle}")
        }
    }

    // Modifie la valeur de la checkBox
    fun updateCheckBox(){
        _checkedFav.value = !_checkedFav.value
    }

    fun addArticle() {
        // Lancement d'une coroutine avec un context optimisé poru les E/S bdd, fichiers, réseau
        viewModelScope.launch(Dispatchers.IO) {

            // Appel de la méthode du repository
            articleRepository.addArticle(article.value, DaoType.ROOM)
        }
    }

    fun deleteArticle() {
        // Lancement d'une coroutine avec un context optimisé poru les E/S bdd, fichiers, réseau
        viewModelScope.launch(Dispatchers.IO) {
            // Appel de la méthode du repository
            articleRepository.deleteArticle(article.value, DaoType.ROOM)
        }
    }

    // Bloc Static qui fournit la factory créant l'instance de ViewModel
    companion object {
        val Factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {

            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(
                modelClass: Class<T>,
                extras: CreationExtras
            ): T {
                val application =
                    checkNotNull(extras[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY])
                return ArticleDetailViewModel(
                    ArticleRepository(
                        // injection de la connexion à la base Room pour article DAO
                        AppDatabase.getInstance(application.applicationContext).articleDAO(),
                        ArticleServiceAPI.ArticleApi.retrofitService,
                    )
                ) as T
            }

        }
    }
}