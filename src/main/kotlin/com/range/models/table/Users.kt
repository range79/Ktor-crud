package com.range.models.table

import com.range.models.Role
import org.jetbrains.exposed.dao.id.LongIdTable

object Users: LongIdTable("users") {
    var email = varchar("email", 255).uniqueIndex()
    val role = enumerationByName("role", 50, Role::class).default(Role.ROLE_USER)
    var password = varchar("password", 255)
    var username = varchar("username", 255)
}
