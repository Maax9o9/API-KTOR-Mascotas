package domain.usecases

import data.models.Pet
import domain.interfaces.IPetRepository

class AddPetUseCase(private val repo: IPetRepository) {
    suspend operator fun invoke(pet: Pet) = repo.add(pet)
}
