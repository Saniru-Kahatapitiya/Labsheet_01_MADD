fun main() {
    val names = arrayOf("sani", "nush", "pera", "uma", "ravi")
    for ((index, name) in names.withIndex()) {
        println("Index $index: $name")
    }
}