package domain.interfaces

import data.models.Pet

interface IPetRepository {
    suspend fun getAll(): List<Pet>
    suspend fun add(pet: Pet)
}
