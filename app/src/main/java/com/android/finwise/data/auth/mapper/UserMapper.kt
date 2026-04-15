package com.android.finwise.data.auth.mapper

import com.android.finwise.data.auth.local.entity.UserEntity
import com.android.finwise.domain.auth.model.user.User

fun User.toEntity(): UserEntity {
    return UserEntity(
        id = id,
        fullName = fullName,
        email = email,
        mobile = mobile,
        dob = dob,
        password = password
    )
}