package oop_00000167618_MohamadRizkiPatriotik.week10

fun runCryptoDashboard() {
    println("\n=== CRYPTO DASHBOARD ===")

    // Step 5 & 6: repository koin + isi data
    val coinRepo = WalletRepository<Coin>()
    coinRepo.add(Coin("BTC", 0.5))
    coinRepo.add(Coin("ETH", 3.2))
    coinRepo.add(Coin("USDT", 1500.0))

    val response = ApiResponse("200 OK", coinRepo.getAll())

    println("Status: ${response.status}")
    response.data.forEach {
        println("Koin: ${it.name} | Saldo: ${it.balance}")
    }

    println("Hasil cari 'et': ${coinRepo.searchByName("et")}")

    val txRepo = WalletRepository<Transaction>()
    txRepo.add(Transaction("TX-001", 0.1))
    txRepo.add(Transaction("TX-002", 250.0))
    txRepo.add(Transaction("TX-003", 12.5))

    println("\n--- Transaksi ---")
    ApiResponse("200 OK", txRepo.getAll()).data.forEach {
        println("ID: ${it.id} | Jumlah: ${it.amount}")

    }
}