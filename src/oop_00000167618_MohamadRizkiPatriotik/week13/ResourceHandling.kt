package oop_00000167618_MohamadRizkiPatriotik.week13


import java.io.File

fun main() {
    // ===== Langkah 1: TANPA use (manual close) =====
    println("=== TEST UNSAFE RESOURCE HANDLING ===")
    val unsafeFile = File("unsafe_logs.txt")
    // Membuka stream secara manual
    val writer = unsafeFile.printWriter()

    writer.println("Log 1: Membuka koneksi database...")
    writer.println("Log 2: Menulis data pengguna...")

    // BAHAYA: Jika terjadi Exception di baris ini (misalnya pembagian dengan nol
    // atau error tak terduga), program akan crash dan writer.close() di bawahnya
    // TIDAK AKAN PERNAH TEREKSEKUSI! File akan terus terkunci oleh OS.

    // Wajib dipanggil secara manual jika tidak memakai blok 'use'
    writer.close()
    println("Proses penulisan unsafe selesai.")

    // ===== Langkah 2: DENGAN use (safe handling) =====
    println("\n=== TEST SAFE RESOURCE HANDLING ===")
    val safeFile = File("safe_logs.txt")

    // Writer akan OTOMATIS di-close saat keluar dari blok kurawal pembungkusnya
    safeFile.printWriter().use { out ->
        for (i in 1..100) {
            out.println("Safe Log entry #$i: System status OK.")
        }
    }
    println("100 baris log berhasil di-generate dengan sangat aman.")

    // ===== Langkah 3: BufferedReader =====
    println("\n=== TEST BUFFERED READER ===")
    // Membaca stream tanpa me-load seluruh file ke RAM
    safeFile.bufferedReader().use { reader ->
        // Kita gunakan sequence dan ambil 5 baris pertama saja
        reader.lineSequence().take(5).forEach { line ->
            println("Stream Read: $line")
        }
    } // File otomatis di-close di sini!
}
