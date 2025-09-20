package com.satyacheck.android.di

import android.content.Context
import android.util.Log
import com.google.ai.client.generativeai.GenerativeModel
import com.satyacheck.android.BuildConfig
import com.satyacheck.android.data.remote.api.EducationalService
import com.satyacheck.android.data.remote.api.SatyaCheckApiClient
import com.satyacheck.android.data.remote.api.TokenManager
import com.satyacheck.android.data.remote.auth.SharedPreferencesTokenManager
import com.satyacheck.android.data.repository.AnalysisRepositoryImpl
import com.satyacheck.android.data.repository.ArticleRepository
import com.satyacheck.android.data.repository.ArticleRepositoryImpl
import com.satyacheck.android.domain.analyzer.GeminiTextAnalyzer
import com.satyacheck.android.domain.repository.AnalysisRepository
import com.satyacheck.android.domain.repository.IArticleRepository
import com.satyacheck.android.utils.TextAnalyzer
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideGenerativeModel(): GenerativeModel {
        val apiKey = BuildConfig.GEMINI_API_KEY
        
        // Log if API key is missing or empty (don't log the actual key for security)
        if (apiKey.isBlank()) {
            Log.e("AppModule", "GEMINI_API_KEY is missing or empty in gradle.properties")
        } else {
            Log.d("AppModule", "GEMINI_API_KEY is configured (key length: ${apiKey.length})")
        }
        
        return GenerativeModel(
            modelName = "gemini-1.5-pro",
            apiKey = apiKey
        )
    }
    
    @Provides
    @Singleton
    fun provideTextAnalyzer(generativeModel: GenerativeModel): TextAnalyzer {
        return GeminiTextAnalyzer(generativeModel)
    }
    
    @Provides
    @Singleton
    fun provideLocalArticleRepository(): ArticleRepository {
        return ArticleRepository()
    }
    
    @Provides
    @Singleton
    fun provideTokenManager(@ApplicationContext context: Context): TokenManager {
        return SharedPreferencesTokenManager(context)
    }
    
    @Provides
    @Singleton
    fun provideSatyaCheckApiClient(tokenManager: TokenManager): SatyaCheckApiClient {
        return SatyaCheckApiClient(tokenManager)
    }
    
    @Provides
    @Singleton
    fun provideArticleRepository(
        apiClient: SatyaCheckApiClient,
        localArticleRepository: ArticleRepository
    ): IArticleRepository {
        return ArticleRepositoryImpl(apiClient, localArticleRepository)
    }
    
    @Provides
    @Singleton
    fun provideAnalysisRepository(
        textAnalyzer: TextAnalyzer, 
        apiClient: SatyaCheckApiClient
    ): AnalysisRepository {
        return AnalysisRepositoryImpl(textAnalyzer, apiClient)
    }
}
