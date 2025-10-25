package com.range.controller


import com.range.dto.UserRequest
import com.range.exception.UserNotFoundException
import com.range.service.UserService
import io.ktor.server.application.Application
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

class UserController (
    private val userService: UserService
){
    fun registerRoutes(app: Application) {
        app.routing {
            post ("/users") {
                print("func started")
                val userRequest = call.receive<UserRequest>()
                val savedUser = userService.save(userRequest)
                call.respond(savedUser)
            }
            get("/users") {
                val users = userService.getAllUsers()
                call.respond(users)
            }
            get("/users/{id}") {
                val userId = call.parameters["id"]?.toLongOrNull()

                val user = userService.findUserById(userId?:throw UserNotFoundException("User not found"))
                call.respond(user)
            }


            patch("/users/{id}") {
                val userId =call.parameters["id"]?.toLongOrNull()
                val userRequest = call.receive<UserRequest>()
                val user = userService.updateUserById(userId,userRequest)
                call.respond(user)
            }
            delete("/users/{id}") {
                val userId = call.parameters["id"]?.toLongOrNull()
                val user = userService.deleteUserById(userId)
                call.respond(user)
            }

        }
    }



}