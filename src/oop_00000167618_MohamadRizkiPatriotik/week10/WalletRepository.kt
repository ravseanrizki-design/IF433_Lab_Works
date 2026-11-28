package oop_00000167618_MohamadRizkiPatriotik.week10

class WalletRepository<T> {
    private val items = mutableListOf<T>()

    fun add(item: T) {
        items.add(item)
    }

    fun getAll(): List<T> = items
}

interface Named {
    val name: String
}

fun <T : Named> WalletRepository<T>.searchByName(keyword: String): List<T> {
    return getAll().filter { it.name.contains(keyword, ignoreCase = true) }
}
