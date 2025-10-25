package com.range.dto

import io.netty.handler.codec.http.HttpStatusClass

class Error(
    status: HttpStatusClass,
    message: String,
    val code: Int,
)