package oop_00000167618_MohamadRizkiPatriotik.week14

open class Rectangle {
    open var width: Int = 0
    open var height: Int = 0
    fun area() = width * height
}

// VIOLATION LSP: Square mengubah perilaku setter Rectangle.
// Rectangle r = Square(); r.width = 5; r.height = 4  -> area seharusnya 20, tapi 16!
class Square : Rectangle() {
    override var width: Int = 0
        set(value) { field = value; super.height = value }
    override var height: Int = 0
        set(value) { field = value; super.width = value }
}
