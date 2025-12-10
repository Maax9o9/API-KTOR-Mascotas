import data.models.Pet
import domain.usecases.AddPetUseCase
import domain.usecases.GetPetsUseCase
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.coroutines.CoroutineScope

fun Route.petRoutes(
    getPetsUseCase: GetPetsUseCase,
    addPetUseCase: AddPetUseCase,
    applicationScope: CoroutineScope,

    ) {

    route("/pets") {

        get("/pets") {
            println(" Recibido GET /pets")
            val pets = getPetsUseCase()
            call.respond(pets)
        }


        post("/pets") {
            println("👉 Recibido POST /pets")
            val pet = call.receive<Pet>()
            addPetUseCase(pet)
            call.respond("ok")
        }

    }
}






fun addPetUseCase(pet: Pet) {
    TODO("Not yet implemented")
}
