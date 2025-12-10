package presentation.routes

import data.models.Product
import domain.usecases.AddProductUseCase
import domain.usecases.GetProductsUseCase
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.coroutines.CoroutineScope

fun Route.productRoutes(
    getProducts: GetProductsUseCase,
    addProduct: AddProductUseCase,
    applicationScope: CoroutineScope
) {

    route("/products") {

        get {
            call.respond(getProducts())
        }

        post {
            val product = call.receive<Product>()
            addProduct(product)
            call.respond("Product added!")
        }
    }
}
