package domain.usecases

import PetRepository
import data.models.Pet

class AddPetUseCase(private val repo: PetRepository) {
    suspend operator fun invoke(pet: Pet) = repo.add(pet)
}
