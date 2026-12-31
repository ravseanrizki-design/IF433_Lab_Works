package oop_00000167618_MohamadRizkiPatriotik.week14


interface DiscountStrategy {
    fun apply(price: Double): Double
}

class StudentDiscount : DiscountStrategy {
    override fun apply(price: Double) = price * 0.80
}

class MemberDiscount : DiscountStrategy {
    override fun apply(price: Double) = price * 0.85
}

// Calculator bergantung pada abstraksi, tidak perlu diubah lagi
class SafeDiscountCalculator(private val strategy: DiscountStrategy) {
    fun calculate(price: Double) = strategy.apply(price)
}

// Diskon baru: cukup tambah class, calculator TIDAK disentuh
class SeniorDiscount : DiscountStrategy {
    override fun apply(price: Double) = price * 0.75
}
