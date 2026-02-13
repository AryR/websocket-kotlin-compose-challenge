package com.ary.capacitycontrol.di

import com.ary.capacitycontrol.data.services.WebSocketService
import com.ary.capacitycontrol.data.repositories.WebSocketRepository
import com.ary.capacitycontrol.domain.repositories.IWebSocketRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideWebSocketService(): WebSocketService = WebSocketService()

    @Provides
    @Singleton
    fun provideWebSocketRepository(service: WebSocketService): IWebSocketRepository = WebSocketRepository(service)
}

