import data.models.Pet
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

class PetRepository {

    private val pets = mutableListOf(
        Pet(1, "Bobby", "Perro"),
        Pet(2, "Mish", "Gato")
    )

    private val mutex = Mutex()

    suspend fun getAll(): List<Pet> = withContext(Dispatchers.IO) {
        delay(150)
        mutex.withLock {
            pets.toList()
        }
    }

    suspend fun add(pet: Pet) = withContext(Dispatchers.IO) {
        delay(150)
        mutex.withLock {
            pets.add(pet)
        }
    }
}
