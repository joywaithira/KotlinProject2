open class Cow{
    open fun sound(){
        println("Moow!Moow!")
    }
}

class Lion : Cow(){
    override fun sound(){          //polymorphism
        println("Roar!!")
    }
}

fun main() {
    var c = Cow()
    c.sound()


    var l  = Lion()
    l.sound()


}
