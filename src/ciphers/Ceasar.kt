package ciphers

object Ceasar : CipherInterface {
    private const val shift = -4

    override fun encrypt(input: ByteArray) : ByteArray {
        val output = ByteArray(input.size)

        input.forEachIndexed { index, byte ->
            output[index] = ((byte + shift) % 128).toByte()
        }

        return output
    }

    override fun decrypt(input: ByteArray): ByteArray {
        val output = ByteArray(input.size)

        input.forEachIndexed { index, byte ->
            output[index] = ((byte + 128 - shift % 128) % 128).toByte()
        }

        return output
    }
}