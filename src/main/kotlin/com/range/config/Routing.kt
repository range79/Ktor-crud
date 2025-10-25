package com.range.config
import com.range.controller.UserController
import io.ktor.server.application.*
import io.ktor.server.routing.routing
import io.ktor.server.plugins.swagger.*
import org.koin.ktor.ext.inject
import kotlin.getValue

fun Application.configureRouting() {
    val userController: UserController by inject()
    userController.registerRoutes(this)
    routing {
        swaggerUI(path = "swagger")
        }
    }
