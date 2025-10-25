package com.range.repository

import com.range.dto.UserRequest
import com.range.exception.UserNotFoundException
import com.range.models.Role
import com.range.models.User
import com.range.models.User.Companion.findById
import org.jetbrains.exposed.sql.transactions.transaction


class UserRepositoryImpl : UserRepository {
    override fun getAllUser(): List<User> {
        return transaction { User.all().toList() }
    }

    override fun findUserById(id: Long): User {
        return transaction {
            findById(id)
                ?: throw UserNotFoundException("User not found with id $id")
        }
    }

    override fun save(userRequest: UserRequest): User = transaction {

        val newUser = User.new {
            username = userRequest.username
            email = userRequest.email
            password = userRequest.password
            role = Role.ROLE_USER
        }
        newUser
    }


    override fun deleteUserById(id: Long) {
        return transaction {
            findUserById(id).delete()
        }
    }

    override fun updateUserById(id: Long, user: User): User = transaction {
        val existingUser = findUserById(id)
        existingUser.apply {
            username = user.username
            email = user.email
            password = user.password
            role = user.role
        }
    }


}