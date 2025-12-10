import data.models.Product
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

class ProductRepository {

    private val products = mutableListOf(
        Product(1, "Croquetas Premium", 450.0),
        Product(2, "Collar Anti-Pulgas", 120.0)
    )

    private val mutex = Mutex()

    suspend fun getAll(): List<Product> = withContext(Dispatchers.IO) {
        delay(150)
        mutex.withLock { products.toList() }
    }

    suspend fun add(product: Product) = withContext(Dispatchers.IO) {
        delay(150)
        mutex.withLock { products.add(product) }
    }
}
