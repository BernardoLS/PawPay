package com.bernardols.pawpay.core.database

import android.content.Context
import androidx.room.Room
import com.bernardols.pawpay.core.database.dao.TransactionDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import kotlin.jvm.java

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun providePawPayDatabase(
        @ApplicationContext context: Context
    ): PawPayDatabase {
        return Room.databaseBuilder(
            context,
            PawPayDatabase::class.java,
            "pawpay_db"
        ).build()
    }

    @Provides
    fun provideTransactionDao(database: PawPayDatabase): TransactionDao {
        return database.transactionDao()
    }
}