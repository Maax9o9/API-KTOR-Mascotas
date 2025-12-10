package domain.usecases

import ProductRepository
import data.models.Product

class AddProductUseCase(private val repo: ProductRepository) {
    suspend operator fun invoke(pet: Product) = repo.add(pet)
}
