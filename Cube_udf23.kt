fun cube(): Int {
    print("Enter Number: ")
    val n = readLine()!!.toInt()

    return n * n * n
}

fun main() {
    val result = cube()
    println("Cube = $result")
}
