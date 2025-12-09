package domain.usecases

import data.models.Product
import domain.interfaces.IProductRepository

class AddProductUseCase(private val repo: IProductRepository) {
    suspend operator fun invoke(pet: Product) = repo.add(pet)
}
