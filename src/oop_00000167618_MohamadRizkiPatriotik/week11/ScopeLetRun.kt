package oop_00000167618_MohamadRizkiPatriotik.week11


// Dipanggil dari main() di Main.kt (hanya boleh ada satu main per package)
fun demoLetRun() {
    println("=== TEST LET FUNCTION ===")
    val name: String? = "Alexander"

    // Mengeksekusi blok hanya jika objek tidak null
    val length = name?.let {
        println("Nama terdeteksi: $it") // 'it' merujuk pada name
        it.length // Mengembalikan nilai expression terakhir
    }
    println("Panjang nama: $length")

}