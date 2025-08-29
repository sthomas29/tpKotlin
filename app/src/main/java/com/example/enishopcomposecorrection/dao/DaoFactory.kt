package com.example.enishopcomposecorrection.dao

import com.example.enishopcomposecorrection.dao.memory.ArticleDaoMemoryImpl

class DaoFactory {
    companion object {
        fun createArticleDao(type: DaoType): ArticleDao {

            return ArticleDaoMemoryImpl()
        }
    }
}