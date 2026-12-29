fun multiply(a: Int, b: Int): Int {
    return a * b
}

fun main() {
    print("Enter First Number: ")
    val a = readLine()!!.toInt()

    print("Enter Second Number: ")
    val b = readLine()!!.toInt()

    val result = multiply(a, b)

    println("Multiplication = $result")
}
