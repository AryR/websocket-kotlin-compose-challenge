package com.ary.capacitycontrol.di

import com.ary.capacitycontrol.data.repositories.CapacityRepository
import com.ary.capacitycontrol.data.repositories.LogRepository
import com.ary.capacitycontrol.domain.repositories.ICapacityRepository
import com.ary.capacitycontrol.domain.repositories.ILogRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object CapacityModule {
    @Provides
    @Singleton
    fun provideCapacityRepository(): ICapacityRepository = CapacityRepository()

    @Provides
    @Singleton
    fun provideLogRepository(): ILogRepository = LogRepository()
}
