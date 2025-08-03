fun whoAmI(value: Any): String {
    return value::class.simpleName ?: "Unknown"
}

fun main() {
    println("para. of 15: ${whoAmI(15)}")
    println("para. of 3.14: ${whoAmI(3.14)}")
    println("para. of 'SLIIT': ${whoAmI("SLIIT")}")
    println("para. of true: ${whoAmI(true)}")
    println("para. of listOf(1,2,3): ${whoAmI(listOf(1,2,3))}")
}