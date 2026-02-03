//Opgave 1:
//Please enter your age
//6
//You are not eligible to vote
fun main(){
    println ("Please enter your age")

    val input = readLine()
    val age = input!!.toInt()

    if (age >= 18){
        println ("You are eligible to vote")
    } else {
     println ("You are not eligible to vote")

    }
}


fun votingage(){
    println ("Enter age")
    val age = readLine()

}