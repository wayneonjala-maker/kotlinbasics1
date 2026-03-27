fun main(){
    //strings
    val course="mit"
    val last_name :String="Uzumaki"
    println("My name is $last_name")
    println("I am learning $course")
    // numbers: integers-whole numbers.int,long,byte,short
    val age: Int=18
    println("My age is $age")
    //long integers
    val mynum:Long=1234567654345678L
    println("My long integer is $mynum")
    println(mynum::class)
    println(age::class)
    //byte
    val newnum:Byte=10
    println(newnum)
    //short
    val x:Short=300
    println(x)
    //floating point numbers-float,double
    val tax: Double=10.6
    println(tax)
    val y:Float=300.56f
    println(y)
    //character type
    val grade: Char='A'
    println(grade)
    //Boolean-True or False
    val is_student=true
    println(is_student::class)
    //typeconversion toInt(),toFloat(),toShort
    val z:Float=300.56f
    println(z)
    println(z.toInt())


}