package ciphers

import kotlin.experimental.xor

object XOR : CipherInterface {
    private const val key = "1337"

    override fun encrypt(input: ByteArray): ByteArray {
        val output = ByteArray(input.size)

        input.forEachIndexed { index, byte ->
//            output[index] = byte ^ (key[index % key.length].toByte())
            output[index] = byte.xor(key[index % key.length].toByte())
        }

        return output
    }

    override fun decrypt(input: ByteArray): ByteArray {
        return encrypt(input)
    }
}