import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.routing.*
import kotlinx.coroutines.*
import domain.usecases.*
import presentation.routes.productRoutes

fun main() {

    val applicationScope = CoroutineScope(
        SupervisorJob() + Dispatchers.Default
    )

    val petRepository = PetRepository()
    val productRepository = ProductRepository()

    embeddedServer(Netty, port = 8080) {

        routing {
            petRoutes(
                GetPetsUseCase(petRepository),
                AddPetUseCase(petRepository),
                applicationScope
            )

            productRoutes(
                GetProductsUseCase(productRepository),
                AddProductUseCase(productRepository),
                applicationScope
            )
        }

    }.start(wait = true)

    Runtime.getRuntime().addShutdownHook(Thread {
        applicationScope.cancel()
    })
}
