package com.jvanev.android.carmate.di

import com.jvanev.android.carmate.data.repository.FineRepository
import com.jvanev.android.carmate.data.repository.InspectionRepository
import com.jvanev.android.carmate.data.repository.InsuranceRepository
import com.jvanev.android.carmate.data.repository.VignetteRepository
import com.jvanev.android.carmate.data.repository.impl.FineRepositoryImpl
import com.jvanev.android.carmate.data.repository.impl.InspectionRepositoryImpl
import com.jvanev.android.carmate.data.repository.impl.InsuranceRepositoryImpl
import com.jvanev.android.carmate.data.repository.impl.VignetteRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {
    @Binds
    fun bindFineRepository(impl: FineRepositoryImpl): FineRepository

    @Binds
    fun bindInspectionRepository(impl: InspectionRepositoryImpl): InspectionRepository

    @Binds
    fun bindInsuranceRepository(impl: InsuranceRepositoryImpl): InsuranceRepository

    @Binds
    fun bindVignetteRepository(impl: VignetteRepositoryImpl): VignetteRepository
}
