fun square(n: Int) {
    println("Square = ${n * n}")
}

fun main() {
    print("Enter Number: ")
    val n = readLine()!!.toInt()

    square(n)
}
