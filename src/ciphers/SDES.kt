package ciphers

import ciphers.CipherInterface
import ciphers.sdes.Key

object SDES : CipherInterface {
    private val key = Key(0b1101101011)

    private fun inputPermitation(input: Int) : Int {
        var ip = 0b00000000
        var lh = 0b0000
        var rh = 0b0000
        var op = 0b00000000

        ip = ip.xor(key.getBit(input, 2, 8).shl(7))
        ip = ip.xor(key.getBit(input, 6, 8).shl(6))
        ip = ip.xor(key.getBit(input, 3, 8).shl(5))
        ip = ip.xor(key.getBit(input, 1, 8).shl(4))
        ip = ip.xor(key.getBit(input, 4, 8).shl(3))
        ip = ip.xor(key.getBit(input, 8, 8).shl(2))
        ip = ip.xor(key.getBit(input, 5, 8).shl(1))
        ip = ip.xor(key.getBit(input, 7, 8).shl(0))

        for(i in 0..3) {
            lh = lh.xor(key.getBit(ip, (4 + i)).shl(i))
        }

        for(i in 0..3) {
            rh = rh.xor(key.getBit(ip, i).shl(i))
        }

        return ip
    }

    override fun encrypt(input: ByteArray): ByteArray {
        val k1 = key.k1()
        val k2 = key.k2()

        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }

    override fun decrypt(input: ByteArray): ByteArray {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }
}