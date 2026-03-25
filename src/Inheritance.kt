//in kotlin use the open keyword to make a class public in order for it to be inherited
open class Animal{
    var age = 2
    var gender = "Male"

}


 open class Horse : Animal(){             //inheritance
    fun movement(){
        println("Horse is galloping")
    }
}

class Cat : Horse(){
    fun sound(){
        println("Meow! Meow!")
    }
}

class Cat{          //how it looks without inheriting
    fun sound(){
        println("Meow! Meow!")
    }
}


fun main(){
    var a = Animal()
    var h = Horse()
    var c = Cat()
}