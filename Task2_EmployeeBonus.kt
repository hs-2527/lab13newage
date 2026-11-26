
fun main() {
    print("Enter department code (IT/HR/OTHER): ")
    val deptCode = readLine()?.trim()?.uppercase() ?: ""

    print("Enter years of experience: ")
    val years = readLine()?.trim()?.toIntOrNull() ?: 0

    print("Enter monthly salary: ")
    val salary = readLine()?.trim()?.toDoubleOrNull() ?: 0.0

    val bonusRate = when {
        deptCode == "IT" && years > 5 -> 0.20
        deptCode == "HR" && years > 3 -> 0.15
        else -> 0.10
    }

    val bonusAmount = salary * bonusRate

    println()
    println("Department: $deptCode")
    println("Bonus percentage: ${bonusRate * 100}%")
    println("Bonus amount: $bonusAmount")
}
