package com.range.service

import com.range.dto.UserRequest
import com.range.dto.UserResponse
import com.range.models.User
import com.range.repository.UserRepository


class UserServiceImpl(
    private val userRepository: UserRepository
) : UserService {
    override fun getAllUsers(): List<UserResponse> {
        return userRepository.getAllUser().map { it.toUserResponse() }
    }

    override fun findUserById(id: Long?): UserResponse {

        return userRepository.findUserById(id!!).toUserResponse()
    }

    override fun save(user: UserRequest): UserResponse {

         return userRepository.save(user).toUserResponse()
    }
    override fun deleteUserById(id: Long?) {

        return userRepository.deleteUserById(id!!)
    }

    override fun updateUserById(id: Long?, user: UserRequest): UserResponse {

        val newUser = User.new { username = user.username; password = user.password }
        return userRepository.updateUserById(id!!, newUser).toUserResponse()
    }

    private fun User.toUserResponse(): UserResponse {
        return UserResponse(
            id = id.value,
            username = username,
            role = role
        )
    }
}