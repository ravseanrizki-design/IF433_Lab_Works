package oop_00000167618_MohamadRizkiPatriotik.week11

// Extension function dengan receiver 'this'
fun String.addGreeting(): String {
    return "Hello, $this"
}

// Extension function dengan parameter
fun String.repeatTimes(n: Int): String {
    return this.repeat(n)
}

// Nullable receiver: 'this' bisa null, jadi harus ditangani
fun String?.isNullOrEmptyCustom(): Boolean {
    return this == null || this.isEmpty()
}
