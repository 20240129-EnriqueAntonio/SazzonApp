package com.example.sazonapp.server

import com.example.sazonapp.server.model.ResponseBase
import io.ktor.server.application.*
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.response.*

val handleException: Application.() -> Unit = {
    install(StatusPages) {
        // Excepciones personalizadas
        exception<CustomExceptions> { call, cause ->
            call.respond(ResponseBase(cause.status, null, cause.description))
        }

        // Cualquier otra excepción no controlada
        exception<Exception> { call, cause ->
            cause.printStackTrace()
            call.respond(ResponseBase(9999, null, "Unknown error"))
        }
    }
}

// Clases de excepciones personalizadas
open class CustomExceptions(val status: Int, val description: String) : Exception(description)

class MissingParamsException(param: String) :
    CustomExceptions(100, "Missing parameter: $param")

class GeneralExceptions(description: String) :
    CustomExceptions(999, description)
