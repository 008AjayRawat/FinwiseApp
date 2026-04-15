package com.android.finwise.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.android.finwise.data.auth.local.dao.UserDao
import com.android.finwise.data.auth.local.entity.UserEntity

@Database(
    entities = [
        UserEntity::class
    ],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao

}