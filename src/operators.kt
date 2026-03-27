//arithmetic operators + - *,/,%
//opertors are used to perform operations on variables and values

fun main() {
    var x = 10
    var y = 5
    //+-addition
    println("The sum of $x and $y is ${x+y}")
    //-minus
    println("The difference of $x and $y is ${x-y}")
    //*-multiplication
    println("The product of $x and $y is ${x*y}")
    //division-/
    println("The didvsion of $x and $y is ${x/y}")
    //modulus-%-the remainder of division
    println("The remainder of division of $x and $y is ${x%y}")
    //increment-adds 1 to variable
    ++x //x=x+1
    println("The new value of x is $x")
    //decrement- decreases the value by 1
    --y
    println("The new value of y is $y")
    //assignment operators-used to assign values to variables =
    var a=30
    println("The value of a is $a")
    //addition assignment operator +=
    a+=5 //x=x+5
    println("The new value of a is $a")

}
