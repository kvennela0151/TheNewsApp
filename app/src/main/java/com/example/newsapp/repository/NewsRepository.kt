package com.example.newsapp.repository

import com.example.newsapp.api.RetrofitInstance
import com.example.newsapp.db.ArticleDatabase
import com.example.newsapp.models.Article

class NewsRepository(val db: ArticleDatabase) {
    suspend fun getHeadlines(countryCode: String, pageNumber: Int)=
        RetrofitInstance.api.getHeadLines(countryCode, pageNumber)

    suspend fun searchNes(seachQuery: String, pageNumber: Int)=
        RetrofitInstance.api.searchForNews(seachQuery, pageNumber)

    suspend fun upsert(article: Article) = db.getArticleDao().upsert(article)

    fun getFavoriteNews() = db.getArticleDao().getAllArcticles()

    suspend fun deleteArticle(article: Article) = db.getArticleDao().deleteArticle(article)
}