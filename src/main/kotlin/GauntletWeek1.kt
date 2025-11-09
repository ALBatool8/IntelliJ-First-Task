import java.util.Locale
import java.util.Locale.getDefault
import kotlin.io.readLine

// GauntletWeek1.kt
fun main() {
    println("------------------------------")
    println("1. String Reverse. ")
    println("------------------------------")
    print("Please enter a word or sentence to reverse: ")
    val inputString = readLine() ?: ""
    val reversedOutput = inputString.reversed()

    println("Input: $inputString")
    println("Output: $reversedOutput")

    println("------------------------------")
    println("2. The Classic FizzBuzz ")
    println("------------------------------")
    print("Please enter the maximum limit for FizzBuzz (e.g., 100): ")
    val limit = readLine()?.toIntOrNull() ?: 100

    for (number in 1..limit) {
        var output: String = if (number % 3 == 0 && number % 5 == 0) {
            "FizzBuzz"
        } else if (number % 3 == 0) {
            "Fizz"
        } else if (number % 5 == 0) {
            "Buzz"
        } else {
            number.toString()
        }
        print(output)
        if (number < limit) {
            print(",")
        }
    }
    println()

    println("------------------------------")
    println("3. Sum of Numbers")
    println("------------------------------")
    print("Please enter the last number to sum up to (e.g., 10): ")
    val lastNumber = readLine()?.toIntOrNull() ?: 10

    var currentSum = 0
    for (i in 1..lastNumber) {
        currentSum += i
    }
    println("The sum of numbers from 1 to $lastNumber is $currentSum.")

    println("------------------------------")
    println("4. Vowel Counter")
    println("------------------------------")
    print("Please enter a word or sentence to count its vowels: ")
    val inputString2 = readLine() ?: ""

    val normalizedString2 = inputString2.lowercase()
    var vowelCount = 0
    for (char in normalizedString2) {
        if (char == 'a' || char == 'e' || char == 'i' || char == 'o' || char == 'u') {
            vowelCount++
        }
    }
    println("String: $inputString2")
    println("There are $vowelCount vowels in the string.")

    println("------------------------------")
    println("Palindrome Checker")
    println("------------------------------")
    print("Please enter a word to check if it's a palindrome: ")
    val inputString3 = readLine() ?: ""

    val normalizedString3 = inputString3.lowercase()
    val reversedString3 = normalizedString3.reversed()
    val isPalindrome: Boolean = normalizedString3 == reversedString3
    println("$inputString3 is a palindrome: $isPalindrome")
}