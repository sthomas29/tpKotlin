package com.example.enishopcomposecorrection.dao

import com.example.enishopcomposecorrection.bo.Article


interface ArticleDao {


    fun insert(article: Article): Long


    fun findById(id: Long): Article?

    fun findAll(): List<Article>

}