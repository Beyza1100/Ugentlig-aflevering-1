fun main (){
    val fullName = "Beyza Yasar"

    val nameParts = fullName.split(" ")
    for (i in 0 until nameParts.size - 1) {
        print (nameParts[i][0]+".")
    }
    print (" "+nameParts.last())
}