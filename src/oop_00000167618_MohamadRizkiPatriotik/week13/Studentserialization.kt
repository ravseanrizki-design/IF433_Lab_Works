package oop_00000167618_MohamadRizkiPatriotik.week13

package oop_001_johnthor.week13

import java.io.File
import java.io.FileNotFoundException

// Langkah 1: struktur data class
data class Student(val name: String, val age: Int, val gpa: Double)

// Langkah 2: Serialization (Object -> CSV)
fun Student.toCsv(): String = "$name,$age,$gpa"

// Deserialization (CSV -> Object)
fun fromCsv(line: String): Student {
    val parts = line.split(",")
    return Student(parts[0], parts[1].toInt(), parts[2].toDouble())
}

// Langkah 3: Save & Load
fun saveStudents(students: List<Student>, path: String) {
    File(path).writeText(students.joinToString("\n") { it.toCsv() })
}

fun loadStudents(path: String): List<Student> {
    return try {
        File(path).readLines().map { fromCsv(it) }
    } catch (e: FileNotFoundException) {
        println("Error: File tidak ditemukan!")
        emptyList()
    }
}

// Langkah 4: Eksekusi utama
fun main() {
    val students = listOf(
        Student("Alice", 20, 3.8),
        Student("Bob", 22, 3.5)
    )
    saveStudents(students, "students.csv")

    val loaded = loadStudents("students.csv")
    println("=== LOADED STUDENT DATA ===")
    loaded.forEach { println(it) }
}
