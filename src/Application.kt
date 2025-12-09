fun main() {
    val petRepo = PetRepository()
    val productRepo = ProductRepository()

    embeddedServer(Netty, port = 8080) {

        routing {
            petRoutes(
                GetPetsUseCase(petRepo),
                AddPetUseCase(petRepo)
            )

            productRoutes(
                GetProductsUseCase(productRepo),
                AddProductUseCase(productRepo)
            )
        }

    }.start(wait = true)
}
