package com.range.dto

data class UserRequest(
    val username: String,
    val password: String,
    var email: String,
)