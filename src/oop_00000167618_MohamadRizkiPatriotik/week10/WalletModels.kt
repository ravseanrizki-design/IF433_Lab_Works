package oop_00000167618_MohamadRizkiPatriotik.week10

data class Coin(override val name: String, val balance: Double) : Named

data class Transaction(val id: String, val amount: Double)
