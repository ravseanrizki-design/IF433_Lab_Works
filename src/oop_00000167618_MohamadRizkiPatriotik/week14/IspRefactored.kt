package oop_00000167618_MohamadRizkiPatriotik.week14


interface Printable {
    fun print(doc: String)
}

interface Scannable {
    fun scan(doc: String): String
}

// (Opsional, pelengkap pemecahan) interface fax terpisah
interface Faxable {
    fun fax(doc: String)
}

// Hanya mengimplementasikan yang relevan
class ModernSimplePrinter : Printable {
    override fun print(doc: String) = println("Printing securely: $doc")
}
