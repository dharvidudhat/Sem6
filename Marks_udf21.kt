fun marks() {
    print("Enter English Marks: ")
    val a = readLine()!!.toInt()

    print("Enter Maths Marks: ")
    val b = readLine()!!.toInt()

    print("Enter Computer Marks: ")
    val c = readLine()!!.toInt()

    val total = a + b + c
    val percentage = total / 3.0

    println("Total Marks = $total")
    println("Percentage = $percentage%")
}

fun main() {
    marks()
}
