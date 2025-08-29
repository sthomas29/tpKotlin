package com.example.enishopcomposecorrection.dao.network

import com.example.enishopcomposecorrection.bo.Article
import com.example.enishopcomposecorrection.dao.ArticleDao


private const val TAG = "ArticleDAONetworkImpl"

class ArticleDaoNetworkImpl : ArticleDao{

    // Bloc statique
    companion object{
    }

    override fun insert(article: Article): Long {
        TODO()
    }

    override fun findById(id: Long): Article? {
        TODO()
    }

    override fun findAll(): List<Article> {
        TODO("Not yet implemented")
    }

    override fun delete(article: Article) {
        TODO("Not yet implemented")
    }
}