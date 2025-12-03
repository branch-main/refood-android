package com.refood.app.di

import com.refood.app.BuildConfig
import com.refood.app.data.repository.AuthRepositoryImpl
import com.refood.app.data.repository.CartRepositoryImpl
import com.refood.app.data.repository.FavoriteRepositoryImpl
import com.refood.app.data.repository.MockRestaurantRepository
import com.refood.app.data.repository.NotificationRepositoryImpl
import com.refood.app.data.repository.OrderRepositoryImpl
import com.refood.app.data.repository.RestaurantRepositoryImpl
import com.refood.app.domain.repository.AuthRepository
import com.refood.app.domain.repository.CartRepository
import com.refood.app.domain.repository.FavoriteRepository
import com.refood.app.domain.repository.NotificationRepository
import com.refood.app.domain.repository.OrderRepository
import com.refood.app.domain.repository.RestaurantRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        impl: AuthRepositoryImpl
    ): AuthRepository
    
    @Binds
    @Singleton
    abstract fun bindCartRepository(
        impl: CartRepositoryImpl
    ): CartRepository
    
    @Binds
    @Singleton
    abstract fun bindOrderRepository(
        impl: OrderRepositoryImpl
    ): OrderRepository
    
    @Binds
    @Singleton
    abstract fun bindNotificationRepository(
        impl: NotificationRepositoryImpl
    ): NotificationRepository
    
    @Binds
    @Singleton
    abstract fun bindFavoriteRepository(
        impl: FavoriteRepositoryImpl
    ): FavoriteRepository
    
    companion object {
        @Provides
        @Singleton
        fun provideRestaurantRepository(
            realRepository: RestaurantRepositoryImpl,
            mockRepository: MockRestaurantRepository
        ): RestaurantRepository {
            return if (BuildConfig.USE_MOCK_DATA) {
                mockRepository
            } else {
                realRepository
            }
        }
    }
}