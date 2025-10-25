package com.range.exception

import io.ktor.http.HttpStatusCode
import io.netty.handler.codec.http.HttpStatusClass
import java.lang.RuntimeException

abstract class AbstractExceptionHandler(val status: HttpStatusCode,message: String): RuntimeException(message)
{
}