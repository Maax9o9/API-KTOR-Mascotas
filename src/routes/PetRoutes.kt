package presentation.routes

import data.models.Pet
import domain.usecases.AddPetUseCase
import domain.usecases.GetPetsUseCase
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.petRoutes(
    getPets: GetPetsUseCase,
    addPet: AddPetUseCase
) {

    route("/pets") {

        get {
            call.respond(getPets())
        }

        post {
            val pet = call.receive<Pet>()
            addPet(pet)
            call.respond("Pet added!")
        }
    }
}
