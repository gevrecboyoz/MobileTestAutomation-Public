package com.migrosone.mobiletestautomation.util

import java.util.UUID

object TestDataFactory {

    fun validUser(): UserData {
        val uid = UUID.randomUUID().toString().take(8)
        return UserData(
            name     = "Test User $uid",
            email    = "test.$uid@migrosone.com",
            password = "Test@1234"
        )
    }

    fun wrongCredentials(): UserData = UserData(
        name     = "",
        email    = "ghost@notmigrosone.com",
        password = "WrongPass999"
    )

    data class UserData(
        val name: String,
        val email: String,
        val password: String
    )
}