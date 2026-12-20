package oop_00000167618_MohamadRizkiPatriotik.week12

fun main() {
    println("=== TEST RUNCATCHING ===")
    // Langkah 1: runCatching dasar
    val result: Result<Int> = runCatching {
        "42X".toInt()
    }
}