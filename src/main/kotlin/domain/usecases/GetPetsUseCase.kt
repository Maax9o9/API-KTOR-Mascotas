package domain.usecases

import PetRepository

class GetPetsUseCase(private val repo: PetRepository) {
    suspend operator fun invoke() = repo.getAll()
}
