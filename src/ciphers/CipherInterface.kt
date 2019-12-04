package ciphers

interface CipherInterface {
    fun encrypt(input: ByteArray) : ByteArray
    fun decrypt(input: ByteArray) : ByteArray
}