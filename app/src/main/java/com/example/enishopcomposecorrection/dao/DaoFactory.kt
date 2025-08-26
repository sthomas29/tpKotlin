package com.example.enishopcomposecorrection.dao

import com.example.enishopcomposecorrection.dao.memory.ArticleDAOMemoryImpl

class DaoFactory {
    companion object {
        fun createArticleDao(type: DAOType): ArticleDAO {

            val dao: ArticleDAO = when (type) {
                DAOType.MEMORY -> ArticleDAOMemoryImpl()
                DAOType.NETWORK -> TODO()
                //else -> throw IllegalArgumentException("Type DAO inconnu") // else facultatif car\
                // le when s'appuie sur les valeurs de l'enum
            }

            return dao
        }
    }
}