fun main() {
    //Jeg  går igennem tallene fra 1 til 100
    for (i in 1..100) {

        // Hvis tallet kan deles med både 3 og 5
        if (i % 3 == 0 && i % 5 == 0) {
            println("FizzBuzz")

            // Hvis tallet kan deles med 3
        } else if (i % 3 == 0) {
            println("Fizz")

            // Hvis tallet kan deles med 5
        } else if (i % 5 == 0) {
            println("Buzz")

            // Ellers udskrives tallet
        } else {
            println(i)
        }
    }
}
