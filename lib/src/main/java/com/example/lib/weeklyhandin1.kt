package com.example.lib

fun main() {
//opgave 1
    exercise1()

//opgave 2
    secondFunction()

//opgave 3
    calculateAverage(21, 37, 86, 56)

//opgave 4
    cprFunction()

//opgave 5
    fifthFunction()

//opgave 6
    sixthFunction()

//opgave 7
    seventhFunction()


//opgave 8
    eigthFunction()
}

//1. A person is elligible to vote if his/her age is greater than or equal to 18. Define a method
// to find out if he/she is elligible to vote. Let the user input their age.
// Get inspiration in the terminal output below:

fun exercise1() {

    //bed brugereb om at indtaste sin alder
    print("enter your age: ")

    //læs brugerens input som tekst
    val ageInput = readLine()!!

    //lav brugerens tekst-input om til Int (tal)
    println("you wrote: ${ageInput.toInt()}")

    //hvis brugerens alder (input) er højere eller lig med 18, print "you are elligable to vote"
    if (ageInput.toInt() >= 18) {
        println("you are elligible to vote")

        //ellers hvis brugerens alder (input) er lavere end 18, print "you are NOT elligeble to vote"
    } else {
        println("you are NOT elligible to vote")
    }
}

//2. Define two functions to print the maximum and the minimum number respectively among three numbers

//lav en function der printer det største af tre tal (a,b,c)
fun getMaxFunction(a: Int, b: Int, c: Int) {
    println(maxOf(a, b, c));
}

//lav en function der printer det mindste af tre tal (a,b,c)
fun getMinFunction(a: Int, b: Int, c: Int) {
    println(minOf(a, b, c));
}

//lav en function der kalder de to ovenstående funktioner
fun secondFunction() {
    getMaxFunction(34, 56, 12)
    getMinFunction(34, 56, 12)
}


//3. Write a Kotlin function named calculateAverage that takes in a list of numbers and returns their average.

//funktion der regner gennemsmittet af fire tal (number1, number2, number3, number4)
fun calculateAverage(number1: Int, number2: Int, number3: Int, number4: Int) {

    //lig tallene sammen og divider med 4
    val theSum: Int = (number1 + number2 + number3 + number4) / 4;

    //print gennemsnittet
    println(theSum)
}


//4. Write a method that returns if a user has input a valid CPR number.
//A valid CPR number has:
//10 Digits. The first 2 digits are not above 31. The middle 2 digits are not above 12.
//The method returns true if the CPR number is valid, false if it is not.

//lav en funktion der tjekker om et cpr nummer er gyldigt
fun cprFunction(): Boolean {

    //bed brugeren om at indtaste sit cprnummer
    print("Enter cpr number: ")

    //læs cprnummer som tekst
    val cprInput = readLine()!!

    //printer hvad brugeren har indatstet
    println("you wrote: ${cprInput}")

    //tjekker om cpr nummer har præcist 10 tal og ellers return "false"
    if (cprInput.length != 10) return false

    //tjekker de første to cifre (dag)
    val day = cprInput.substring(0, 2).toInt()


    //tjekker de næste to cifre (måned)
    val month = cprInput.substring(2, 4).toInt()

//tjek om dag er mellem 1 og 31 og om måned er mellem 1 og 12 (for at det er gyldigt)
    if (day in 1..31 && month in 1..12) {

        //hvis de er inden for det gyldige grænser return "true" ellers return "false"
        return true
    } else {
        return false
    }
}
// jeg har har her gjort det så godt jeg kunne. Jeg kan ikke finde frem til løsningen,
// men tænker ikke det kan være langt fra.


//5. Write a program that prints the numbers from 1 to 100. But for multiples of three print “Fizz”
// instead of the number and for the multiples of five print “Buzz”.
// For numbers which are multiples of both three and five print “FizzBuzz”.

fun fifthFunction() {

    //lav et loop med tak fra 1-100
    for (i in 1..100) {

        //when (lidt ligesom if/else)
        when {

            //hvis tallet kan divideres med 3 print "fizz"
            i % 3 == 0 -> println("fizz")

            //hvis tallet kan divideres med 5 print "buzz"
            i % 5 == 0 -> println("buzz")

            //hvis tallet kan divideres med både 3 og 5 print "fizzbuzz"
            i % 3 == 0 && i % 5 == 0 -> println("fizzbuzz")

            //ellers print tallet som det er feks "32"
            else -> println(i)
        }
    }
}


//6. Write a program that takes your full name as input and displays the abbreviations of the first
// and middle names except the last name which is displayed as it is.
//For example, if your name is Robert Brett Roser, then the output should be R.B. Roser.
// Or Benjamin Dalsgaard Hughes will be B.D. Hughes


//lav funktion der med val bestemmer fornavn, mellemnavn og efternavn
fun sixthFunction() {
    val firstName = "Carla"
    val secondName = "Isabel"
    val lastName = "Leiton"

//print det første bogstav i fornavn med efterfølgende punktum
    println(firstName[0] + ".");

    //print det første bogstav i mellemnavn med efterfølgende punktum
    println(secondName[0] + ".");

    //print hele efternavn
    println(lastName);
}

// har kigget på w3 schools og havde rigtig svært ved denne opgave
// mit andet bud er noget a la nedenstående, men kunne ikke komme videre i opgaven

fun sixthFunction2() {

    //lav fulde navn som en string
    val fullName = "Carla Isabel Leiton"

    //splitter navnet op ved mellemrum
    val partedName = fullName.split(" ")

    //tom string til resultatet
    var result1 = ""


}

//7. Write a program that takes a numerical grade (0-100) as input and prints out the
// corresponding american letter grade. Implement a function calculateGrade that takes an integer
// parameter representing the grade and returns a string representing the letter grade according
// to the following scale:
//90-100: "A"
//80-89: "B"
//70-79: "C"
//60-69: "D"
//Below 60: "F"

//lav karakterer fra 1-100 til karakterer fra a-f
fun calculateTheGrade(grade: Int): String {

    //her sætter vi reglen (som bestemt i opgaven )
    // for hvornår vi skal ændre hvilken karakter til hvilket bogstav
    return when {
        grade >= 90 && grade <= 100 -> "a"
        grade >= 80 -> "b"
        grade >= 70 -> "c"
        grade >= 60 -> "d"
        else -> "f"
    }

}

//her tester vi lige funktionen
fun seventhFunction() {

    //eksempel på karakter
    val grade = 12

    //kalder funktionen og gemmer eksemplet op karakter
    val returnGrade = calculateTheGrade(grade)

    //printer resultatet
    println(returnGrade)
}


//8.
//Write a Kotlin function named filterWordsByLength that takes in a list of strings and a minimum length,
// and returns a list containing only the words that have a length greater than or equal to the
// specified minimum length.
//Use filter function and lambda expressions

fun eigthFunction() {

//lav en liste af ord
    val words = listOf("harry", "hermione", "ron", "dumbledore", "snape", "dudley")

//kald funktionen med en minimum længde på x(6)
    val filteredWords = filterWordsByLength(words, 6)

//print funktionen
    println(filteredWords)
}

//lav funktion der filtrerer ord efter minimum længde
fun filterWordsByLength(words: List<String>, minLength: Int): List<String> {

    //brug filter og lambdan til at finde de ord der har en værdi >= x(6)
    return words.filter { word ->
        word.length >= minLength
    }
}


//Advanced (Optional)
//ISBN validation
//The ISBN-10 format is 9 digits (0 to 9) plus one check character (either a digit or an X only). In the case the check character is an X, this represents the value '10'. These may be communicated with or without hyphens, and can be checked for their validity by the following formula:
//
//Copy
//(x1 * 10 + x2 * 9 + x3 * 8 + x4 * 7 + x5 * 6 + x6 * 5 + x7 * 4 + x8 * 3 + x9 * 2 + x10 * 1) mod 11 == 0
//If the result is 0, then it is a valid ISBN-10, otherwise it is invalid.
//Example
//Let's take the ISBN-10 3-598-21508-8. We plug it in to the formula, and get:
//
//Copy
//(3 * 10 + 5 * 9 + 9 * 8 + 8 * 7 + 2 * 6 + 1 * 5 + 5 * 4 + 0 * 3 + 8 * 2 + 8 * 1) mod 11 == 0
//Given a string the program should check if the provided string is a valid ISBN-10. Putting this into place requires some thinking about preprocessing/parsing of the string prior to calculating the check digit for the ISBN.
//The program should be able to verify ISBN-10 both with and without separating dashes.
