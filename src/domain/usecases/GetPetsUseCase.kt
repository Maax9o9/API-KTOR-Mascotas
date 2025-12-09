package domain.usecases

import domain.interfaces.IPetRepository

class GetPetsUseCase(private val repo: IPetRepository) {
    suspend operator fun invoke() = repo.getAll()
}
