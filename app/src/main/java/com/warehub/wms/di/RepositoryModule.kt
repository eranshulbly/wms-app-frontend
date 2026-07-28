package com.warehub.wms.di

import com.warehub.wms.feature.auth.data.repository.AuthRepositoryImpl
import com.warehub.wms.feature.auth.domain.repository.AuthRepository
import com.warehub.wms.feature.packing.data.repository.PackingRepositoryImpl
import com.warehub.wms.feature.packing.domain.repository.PackingRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindPackingRepository(impl: PackingRepositoryImpl): PackingRepository
}
