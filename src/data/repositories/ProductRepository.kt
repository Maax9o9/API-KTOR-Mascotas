package data.repositories

import data.models.Product
import domain.interfaces.IProductRepository
import kotlinx.coroutines.delay

class ProductRepository : IProductRepository {

    private val products = mutableListOf(
        Product(1, "Croquetas Premium", 450.0),
        Product(2, "Collar Anti-Pulgas", 120.0)
    )

    override suspend fun getAll(): List<Product> {
        delay(200)
        return products
    }

    override suspend fun add(product: Product) {
        delay(200)
        products.add(product)
    }
}
