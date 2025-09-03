package com.example.enishopcomposecorrection.repository

import com.example.enishopcomposecorrection.bo.Article
import com.example.enishopcomposecorrection.dao.ArticleDAO
import com.example.enishopcomposecorrection.dao.DaoFactory
import com.example.enishopcomposecorrection.dao.DaoType
import com.example.enishopcomposecorrection.dao.network.ArticleServiceAPI

class ArticleRepository(

    private val articleDAORoomImpl: ArticleDAO,

    // Injection Service Retrofit
    private val articleAPI: ArticleServiceAPI

) {
    // On va mettre à jour tout le repository pour utiliser le DaoType.NETWORK à la place de ROOM
    // en local

    private val articleDAOMemoryImpl = DaoFactory.createArticleDao(DaoType.MEMORY)

    // Ajout de la méthode getCategories via Retrofit
    suspend fun getCategories(): List<String> {
        return articleAPI.getCategories()
    }

    // Modification pour passer via le Service Retrofit
    suspend fun getArticle(id : Long, daoType: DaoType) : Article? {
        return when (daoType) {
            //DaoType.MEMORY -> articleDAOMemoryImpl.findById(id)
            DaoType.NETWORK -> articleAPI.getArticleById(id)
            else -> articleDAORoomImpl.findById(id)
        }
    }

    suspend fun getAllArticles(daoType: DaoType = DaoType.NETWORK): List<Article> {
        return when(daoType){
            DaoType.NETWORK -> articleAPI.getArticles()
            else -> articleDAORoomImpl.findAll()
        }

    }

    suspend fun addArticle(article: Article, daoType: DaoType = DaoType.NETWORK) : Long {
        return when(daoType){
            DaoType.NETWORK -> articleAPI.addArticle(article)
            else -> articleDAORoomImpl.insert(article)
        }
    }

    suspend fun deleteArticle(article: Article, daoType: DaoType = DaoType.NETWORK){
        return when(daoType){
            DaoType.NETWORK -> TODO()
            else -> articleDAORoomImpl.delete(article)
        }
    }
}