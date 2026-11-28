package oop_00000167618_MohamadRizkiPatriotik.week11

data class User(var name: String = "", var age: Int = 0)

fun main () {
    println("\n=== TEST APPLY ===")
    val user = User().apply {
        name = "Alex"
        age = 25
