package com.alixmontesinos.zero.di



import android.content.Context
import com.alixmontesinos.zero.data.datastore.ThemePreferences
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataStoreModule {
    @Provides @Singleton
    fun provideThemePreferences(@ApplicationContext ctx: Context) = ThemePreferences(ctx)
}
