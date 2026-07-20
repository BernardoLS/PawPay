package com.bernardols.pawpay.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.bernardols.pawpay.core.database.dao.TransactionDao
import com.bernardols.pawpay.core.database.entity.TransactionEntity

@Database(entities = [TransactionEntity::class], version = 1, exportSchema = false)
abstract class PawPayDatabase: RoomDatabase() {
    abstract fun transactionDao(): TransactionDao
}