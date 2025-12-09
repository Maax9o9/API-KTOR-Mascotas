package domain.usecases

import domain.interfaces.IProductRepository

class GetProductsUseCase(private val repo: IProductRepository) {
    suspend operator fun invoke() = repo.getAll()
}
