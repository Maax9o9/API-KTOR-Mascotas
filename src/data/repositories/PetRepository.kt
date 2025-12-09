package data.repositories

import data.models.Pet
import domain.interfaces.IPetRepository
import kotlinx.coroutines.delay

class PetRepository : IPetRepository {

    private val pets = mutableListOf(
        Pet(1, "Bobby", "Perro"),
        Pet(2, "Mish", "Gato")
    )

    override suspend fun getAll(): List<Pet> {
        delay(200)
        return pets
    }

    override suspend fun add(pet: Pet) {
        delay(200)
        pets.add(pet)
    }
}
