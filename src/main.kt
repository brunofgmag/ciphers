import ciphers.Ceasar
import ciphers.SDES
import ciphers.XOR

fun main() {
    val inputText = "Hello! This is a text for my cipher algorithms, 0n1y 4 l3375 ! @ # $ % ^& * ( )"
    val ceasarEnc = Ceasar.encrypt(inputText.toByteArray())
    val ceasarDec = Ceasar.decrypt(ceasarEnc)

    println("Ceasar Cipher:")
    println(inputText)
    println(String(ceasarEnc))
    println(String(ceasarDec))

    val xorEnc = XOR.encrypt(inputText.toByteArray())
    val xorDec = XOR.decrypt(xorEnc)

    println("\nXOR Cipher:")
    println(inputText)
    println(String(xorEnc))
    println(String(xorDec))

    println("\nS-DES Cipher:")
    val outputArray = SDES.encrypt(inputText.toByteArray())
    println(String(outputArray))
    println(String(SDES.decrypt(outputArray)))
}