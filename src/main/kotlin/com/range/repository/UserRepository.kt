package com.range.repository

import com.range.dto.UserRequest
import com.range.models.User


interface UserRepository {

    fun getAllUser(): List<User>
    fun findUserById(id: Long): User
    fun save(userRequest: UserRequest): User
    fun deleteUserById(id: Long)
    fun updateUserById(id: Long,user:User): User

}
