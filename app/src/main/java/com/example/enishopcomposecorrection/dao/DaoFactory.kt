package com.example.enishopcomposecorrection.dao

import com.example.enishopcomposecorrection.dao.memory.ArticleDaoMemoryImpl

class DaoFactory {
    companion object {
        fun createArticleDao(type: DaoType): ArticleDao {

            val dao: ArticleDao = when (type) {
                DaoType.MEMORY -> ArticleDaoMemoryImpl()
                DaoType.NETWORK -> TODO()
                //else -> throw IllegalArgumentException("Type DAO inconnu") // else facultatif car\
                // le when s'appuie sur les valeurs de l'enum
            }

            return dao
        }
    }
}