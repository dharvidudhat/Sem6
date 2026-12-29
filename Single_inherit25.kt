open class Person {
    var name: String = ""
    var age: Int = 0
}

class Student : Person() {
    var rollno: Int = 0

    fun display() {
        println("Roll No = $rollno")
        println("Name = $name")
        println("Age = $age")
    }
}

fun main() {
    val s = Student()

    s.name = "Rahul"
    s.age = 20
    s.rollno = 101

    s.display()
}
