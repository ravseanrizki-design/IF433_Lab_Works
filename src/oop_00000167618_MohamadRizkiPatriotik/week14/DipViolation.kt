package oop_00000167618_MohamadRizkiPatriotik.week14


class MySQLDatabase {
    fun query(sql: String): List<String> = listOf("data1", "data2")
}

// VIOLATION DIP: terikat langsung ke implementasi konkret
class UserService {
    private val database = MySQLDatabase() // Hard-coded! Tightly coupled!
    fun getUser(id: Int) = database.query("SELECT * FROM users WHERE id=$id")
}
