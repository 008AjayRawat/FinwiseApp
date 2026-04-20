package com.android.finwise.data.auth.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.android.finwise.data.auth.local.entity.UserEntity

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(
        user: UserEntity
    )

    @Query("SELECT * FROM USERS WHERE email = :email AND password = :password LIMIT 1")
    suspend fun getUserByEmailAndPassword(
        email: String,
        password: String
    ): UserEntity?

}