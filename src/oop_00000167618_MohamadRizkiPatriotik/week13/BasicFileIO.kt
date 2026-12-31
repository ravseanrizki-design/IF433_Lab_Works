package oop_00000167618_MohamadRizkiPatriotik.week13


import java.io.File

fun main() {
    // Langkah 1: writeText (menimpa isi file)
    println("=== TEST WRITE TEXT ===")
    val file = File("notes.txt")
    file.writeText("Line 1: Inisialisasi sistem.\n")
    println("File berhasil dibuat dan ditulis.")

    // Langkah 2: appendText (menambah tanpa menimpa)
    file.appendText("Line 2: Menambahkan konfigurasi baru.\n")
    println("Teks berhasil di-append.")

    // Langkah 3: readText & readLines
    println("\n=== TEST READ TEXT ===")
    val fullContent = file.readText() // Mengambil seluruh isi file sebagai satu String
    println("Membaca sekaligus:\n$fullContent")

    println("=== TEST READ LINES ===")
    val lines = file.readLines() // Mengambil per baris sebagai List<String>
    lines.forEachIndexed { index, line ->
        println("Isi Index $index: $line")
    }
}
