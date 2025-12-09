package domain.interfaces

import data.models.Product

interface IProductRepository {
    suspend fun getAll(): List<Product>
    suspend fun add(product: Product)
}
