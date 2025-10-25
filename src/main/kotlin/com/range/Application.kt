package com.range;

import com.range.config.configureRouting
import com.range.config.configureSerialization
import com.range.controller.UserController
import com.range.exception.AbstractExceptionHandler
import com.range.models.table.Users
import com.range.repository.UserRepository
import com.range.repository.UserRepositoryImpl
import com.range.service.UserService
import com.range.service.UserServiceImpl
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpMethod
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.cors.routing.CORS
import io.ktor.server.plugins.statuspages.StatusPages
import io.ktor.server.response.respondText
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction
import org.koin.dsl.module
import org.koin.ktor.plugin.Koin

fun main(args: Array<String>) {
    EngineMain.main(args)
}

val appModule = module {
    single<UserRepository> { UserRepositoryImpl() }
    single<UserService> { UserServiceImpl(get()) }
    single { UserController(get()) }
}

fun Application.module() {
    install(Koin) { modules(appModule) }
    install(CORS) {
        anyHost()
        allowHeader(HttpHeaders.ContentType)
        allowHeader(HttpHeaders.Authorization)
        allowMethod(HttpMethod.Options)
        allowMethod(HttpMethod.Get)
        allowMethod(HttpMethod.Post)
        allowMethod(HttpMethod.Put)
        allowMethod(HttpMethod.Delete)
        allowMethod(HttpMethod.Patch)

    }
    install(StatusPages) {
        exception<Throwable> { call, cause ->
            if (cause is AbstractExceptionHandler) {
                call.respondText( "${cause.message}" , status = cause.status)
            }
            else if(cause is NullPointerException){
                call.response.status(HttpStatusCode.BadRequest)
            }

        }
}

    configureSerialization()
    configureRouting()

    transaction {
        SchemaUtils.create(Users)
    }
}
