fun main() {

    //Standard Library Functions

    var number = Math.sqrt(169.0)
    println(number)

    println()

    var num = Math.max(30,56)
    println(num)

    //Calling is done in the main function
    day()

    println()

    student("John",20)
    student("Mark", 19)

}


//User Defined Functions
fun day(){
    println("Today is Wednesday")
}

fun student(name:String,age:Int){
    println("$name is $age years old")
}