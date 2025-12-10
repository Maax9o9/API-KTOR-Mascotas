package domain.usecases

import ProductRepository

class GetProductsUseCase(private val repo: ProductRepository) {
    suspend operator fun invoke() = repo.getAll()
}
