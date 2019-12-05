import ciphers.Ceasar
import ciphers.XOR
import ciphers.sdes.Key

fun main(args: Array<String>) {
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

    val key = Key(0b1010000010)
    println("\nS-DES Cipher:")
    println(key.k1())
    println(key.k2())
}