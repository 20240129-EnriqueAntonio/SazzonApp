package com.example.sazonapp.server

import android.app.Service
import android.content.Intent
import android.os.IBinder
import com.example.sazonapp.server.repositories.UserRepository
import com.example.sazonapp.server.repositories.UserRepositoryImp
import io.ktor.server.application.*
import io.ktor.server.engine.embeddedServer
import io.ktor.server.cio.CIO
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.serialization.gson.*
import io.ktor.server.http.content.defaultResource
import io.ktor.server.http.content.resources
import io.ktor.server.http.content.static
import org.koin.dsl.module
import org.koin.ktor.plugin.Koin

class HttpService : Service() {
    override fun onCreate() {
        super.onCreate()

        Thread {
            embeddedServer(
                factory = CIO, // ✅ usa CIO en lugar de Netty
                port = 8080,
                host = "0.0.0.0"
            ) {
                install(ContentNegotiation) { gson { setPrettyPrinting() } }
                handleException()
                install(Koin) {
                    modules(
                        module {
                            single<UserRepository> { UserRepositoryImp() }
                        }
                    )
                }
                install(Routing) {
                    // ✅ Sirve archivos desde assets/web
                    // ✅ Servir archivos estáticos desde resources/web
                    static("/") {
                        resources("web")
                        defaultResource("web/index.html")
                    }

                    // Ruta API opcional
                    get("/api/status") {
                        call.respondText("Servidor Ktor Android corriendo 🚀")
                    }
                }
            }.start(wait = false) // ✅ no bloquear el hilo
        }.start()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
