fun main() {
    print("What is your name? ")
    // Use readln() for a cleaner approach in modern Kotlin
    val userName = readln()

    print("How old are you? ")
    val age = readln()
    println("Hello, good afternoon $userName, you are $age years old")

    // Ask user for two numbers and display the sum
    print("Enter first number: ")
    // !! tells Kotlin "I promise this won't be null", or use toInt()
    val num1 = readln().toInt()

    print("Enter second number: ")
    val num2 = readln().toInt()

    val sum = num1 + num2
    println("The sum is $sum")
}

