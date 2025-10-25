package com.range.dto

import com.range.models.Role
import org.jetbrains.exposed.dao.id.EntityID

data class UserResponse(
    var id:Long,
    var username: String,
    var role: Role,
)