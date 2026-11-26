
fun greet(
    name: String = "Harshit",
    greeting: String = "Welcome"
) {
    println("$greeting, $name!")
}

fun namedGreeting(name: String, greeting: String) {
    println("$greeting, $name!!")
}

fun printNumbers(vararg numbers: Int) {
    for (number in numbers) {
        print("$number ")
    }
    println()
}

fun applyOperation(numbers: List<Int>, operation: (Int) -> Int): List<Int> {
    return numbers.map(operation)
}

fun main() {

    println("---- Default arguments ----")
    greet()
    greet(greeting = "Good morning", name = "Harshit")

    println()
    println("---- Named arguments ----")
    namedGreeting(greeting = "Hello", name = "Harshit")

    println()
    println("---- Vararg arguments ----")
    printNumbers(10, 20, 30, 40, 50)

    println()
    println("---- Higher-order function ----")
    val numbers = listOf(1, 2, 3, 4, 5)

    println("Original list: $numbers")

    val squaredNumbers = applyOperation(numbers) { it * it }

    println("After lambda (square): $squaredNumbers")
}
