package oop_00000167618_MohamadRizkiPatriotik.week14

fun main() {
    println("=== SRP ===")
    val user = User("Alice", "alice@mail.com", 20)
    if (UserValidator().validate(user)) {
        UserRepository().save(user)
        EmailService().sendWelcome(user)
    }

    println("\n=== OCP ===")
    println("Student : ${SafeDiscountCalculator(StudentDiscount()).calculate(100.0)}")
    println("Member  : ${SafeDiscountCalculator(MemberDiscount()).calculate(100.0)}")
    println("Senior  : ${SafeDiscountCalculator(SeniorDiscount()).calculate(100.0)}")

    println("\n=== LSP ===")
    val shapes: List<Shape> = listOf(SafeRectangle(5, 4), SafeSquare(4))
    shapes.forEach { println("${it::class.simpleName} area = ${it.area()}") }

    println("\n=== ISP ===")
    ModernSimplePrinter().print("laporan.pdf")

    println("\n=== DIP ===")
    println(SafeUserService(PostgresDatabase()).getUser(1))

    println("\n=== TUGAS: E-Commerce ===")
    val processor = SafeOrderProcessor(CsvOrderRepository("orders.csv"), EmailNotifier())
    processor.processOrder("Laptop", 10_000_000.0, VipPricing())
    processor.processOrder("Mouse", 150_000.0, RegularPricing())
}
