package com.example.sazonapp.server.controller

import com.example.sazonapp.server.model.ResponseBase
import com.example.sazonapp.server.model.User
import com.example.sazonapp.server.services.UserServices
import io.ktor.server.application.call
import io.ktor.server.http.content.resources
import io.ktor.server.http.content.static
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import org.koin.ktor.ext.inject

fun Route.userController(){
    val userServices by inject<UserServices>()

    get("/user") {
        call.respond(ResponseBase(data = userServices.userList()))
    }

    post("/user") {

        val person = call.receive<User>()
        call.respond(ResponseBase(data = userServices.addUser(person)))
    }

    delete("/user") {
        val id = call.parameters["id"]?.toInt()!!
        call.respond(ResponseBase(data = userServices.removeUser(id)))
    }


}