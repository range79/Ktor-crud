package com.range.service

import com.range.dto.UserRequest
import com.range.dto.UserResponse
import org.h2.engine.User

interface UserService {
    fun getAllUsers(): List<UserResponse>
    fun findUserById(id: Long?): UserResponse
    fun save(user: UserRequest): UserResponse
    fun deleteUserById(id: Long?)
    fun updateUserById(id: Long?,user: UserRequest): UserResponse
}
