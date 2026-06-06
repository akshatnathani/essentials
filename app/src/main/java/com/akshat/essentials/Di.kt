package com.akshat.essentials

import android.content.Context
import androidx.room.Room
import com.akshat.essentials.data.local.EssentialsDao
import com.akshat.essentials.data.local.EssentialsDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object Di {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): EssentialsDatabase {
        return Room.databaseBuilder(context, EssentialsDatabase::class.java, "essentials.db").build()
    }

    @Provides
    fun provideDao(database: EssentialsDatabase): EssentialsDao = database.essentialsDao()
}

