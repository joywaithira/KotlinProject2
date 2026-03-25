//Constructors are the varriables inside the brackets found at the line class is found
class Dog(var breed: String, var age: Int, var gender: String) {

    fun bark(){
        println("Woof!Woof!")
    }


}


fun main(){

    var dog1 = Dog("German Shepherd", 3, "Male")
    println(dog1.breed)
    dog1.bark()           //calling functions don't say println

    var dog2 = Dog("Siberian Husky", 4, "Female")
}
