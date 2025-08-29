package com.example.enishopcomposecorrection.dao

import com.example.enishopcomposecorrection.dao.memory.ArticleDAOMemoryImpl

class DaoFactory {
    companion object {
        fun createArticleDao(type: DaoType): ArticleDAO {

            return ArticleDAOMemoryImpl()
        }
    }
}