
fun main() {
    print("Enter an integer: ")
    val number = readLine()?.trim()?.toLongOrNull()

    if (number == null) {
        println("Invalid integer input.")
        return
    }

    val digits = number.toString().filter { it.isDigit() }

    val digitSum = digits.sumOf { it.digitToInt() }
    val average = digitSum.toDouble() / digits.length

    println("Digits: ${digits.toCharArray().joinToString(" ")}")
    println("Sum of digits: $digitSum")
    println("Number of digits: ${digits.length}")
    println("Average of digits: $average")
}
