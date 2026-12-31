package oop_00000167618_MohamadRizkiPatriotik.week13


import java.io.File
import java.io.FileNotFoundException

// 1. Model data
data class TradeRecord(
    val id: Int,
    val symbol: String,
    val type: String,
    val margin: Double,
    val pnl: Double
)

// 2. Serialization
fun TradeRecord.toCsv(): String = "$id,$symbol,$type,$margin,$pnl"

// 3 + 4. Deserialization yang robust: nullable + try-catch
fun fromCsvTrade(line: String): TradeRecord? {
    return try {
        val parts = line.split(",")
        TradeRecord(
            id = parts[0].toInt(),
            symbol = parts[1],
            type = parts[2],
            margin = parts[3].toDouble(),
            pnl = parts[4].toDouble()
        )
    } catch (e: Exception) { // NumberFormatException, IndexOutOfBoundsException, dll.
        println("(Log) Data korup diabaikan: $line")
        null
    }
}

// 5. Write system
fun saveTrades(trades: List<TradeRecord>, path: String) {
    File(path).printWriter().use { writer ->
        trades.forEach { writer.println(it.toCsv()) }
    }
}

// 6. Load system (safe skip)
fun loadTrades(path: String): List<TradeRecord> {
    return try {
        File(path).readLines().mapNotNull { fromCsvTrade(it) }
    } catch (e: FileNotFoundException) {
        println("Error: File $path tidak ditemukan!")
        emptyList()
    }
}

fun main() {
    // 7. Mock data
    val trades = listOf(
        TradeRecord(1, "BTCUSDT", "Long", 100.0, 25.5),
        TradeRecord(2, "ETHUSDT", "Short", 50.0, -10.25),
        TradeRecord(3, "SOLUSDT", "Long", 75.0, 12.0)
    )
    saveTrades(trades, "crypto_trades.csv")

    // 8. Injecting malformed data
    File("crypto_trades.csv").appendText("CORRUPT_ID,DOGEUSDT,Hold,XX,YY\n")

    // 9. Aggregation
    val loadedData = loadTrades("crypto_trades.csv")
    val totalPnl = loadedData.sumOf { it.pnl }

    // 10. Final execution
    println("=== RIWAYAT TRANSAKSI VALID ===")
    loadedData.forEach { println(it) }
    println("==== TOTAL PnL BERSIH: $totalPnl ====")
}
