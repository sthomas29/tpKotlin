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
    suspend fun getArticle(id : Long, daoType: DaoType = DaoType.MEMORY) : Article? {
        return when (daoType) {
            //DaoType.MEMORY -> articleDAOMemoryImpl.findById(id)
            DaoType.NETWORK -> articleAPI.getArticleById(id)
            else -> articleDAORoomImpl.findById(id)
        }
    }
    fun getAllArticles(daoType: DaoType = DaoType.MEMORY): List<Article> {
        return when(daoType){
            DaoType.MEMORY -> articleDAOMemoryImpl.findAll()
            else -> articleDAORoomImpl.findAll()
        }

    }
    fun addArticle(article: Article, daoType: DaoType = DaoType.MEMORY) : Long {
        return when(daoType){
            DaoType.MEMORY -> articleDAOMemoryImpl.insert(article)
            else -> articleDAORoomImpl.insert(article)
        }
    }

    fun deleteArticle(article: Article, daoType: DaoType = DaoType.MEMORY){
        return when(daoType){
            DaoType.MEMORY -> articleDAOMemoryImpl.delete(article)
            else -> articleDAORoomImpl.delete(article)
        }
    }
}