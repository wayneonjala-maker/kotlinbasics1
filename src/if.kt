fun main(){
    /*
    if-used to specify a block of code to be executed if agiven condition is true
    if (condition){
    //block of code to be executed if condition ois true
    }
     */
    val x=5
    if (x>=3){
        println("$x is greater than 3")
    }
    //if ..else
    /*
    if (condition){
    //block of code to be executed if condition is true
    }else

     */
    print("Enter your age :")
    var age=readLine()!!.toInt()
    if(age >=18) {
        println("You can vote")
    }else{
        println("You can't vote")
    }
}