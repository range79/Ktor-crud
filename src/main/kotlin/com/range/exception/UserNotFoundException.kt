package com.range.exception

import io.ktor.http.HttpStatusCode

class UserNotFoundException(message: String)
    : AbstractExceptionHandler(HttpStatusCode.NotFound, message)
