package ciphers

import ciphers.CipherInterface
import ciphers.sdes.Key

object SDES : CipherInterface {
    private val key = Key(0b1101101011)
    private val s0 = Array(4) {
        Array(4) {1; 0; 3; 2}
        Array(4) {3; 2; 1; 0}
        Array(4) {0; 2; 1; 3}
        Array(4) {3; 1; 3; 2}
    }
    private val s1 = Array(4) {
        Array(4) {0; 1; 2; 3}
        Array(4) {2; 0; 1; 3}
        Array(4) {3; 0; 1; 0}
        Array(4) {2; 1; 0; 3}
    }

    private fun inputPermitation(input: Int) : Int {
        var ip = 0b00000000

        ip = ip.xor(key.getBit(input, 2, 8).shl(7))
        ip = ip.xor(key.getBit(input, 6, 8).shl(6))
        ip = ip.xor(key.getBit(input, 3, 8).shl(5))
        ip = ip.xor(key.getBit(input, 1, 8).shl(4))
        ip = ip.xor(key.getBit(input, 4, 8).shl(3))
        ip = ip.xor(key.getBit(input, 8, 8).shl(2))
        ip = ip.xor(key.getBit(input, 5, 8).shl(1))
        ip = ip.xor(key.getBit(input, 7, 8).shl(0))

        return ip
    }

    private fun expandPermutate(input: Int) : Int {
        var op = 0b00000000

        op = op.xor(key.getBit(input, 4, 4).shl(7))
        op = op.xor(key.getBit(input, 2, 4).shl(6))
        op = op.xor(key.getBit(input, 1, 4).shl(5))
        op = op.xor(key.getBit(input, 3, 4).shl(4))
        op = op.xor(key.getBit(input, 2, 4).shl(3))
        op = op.xor(key.getBit(input, 3, 4).shl(2))
        op = op.xor(key.getBit(input, 4, 4).shl(1))
        op = op.xor(key.getBit(input, 1, 4).shl(0))

        return op
    }

    private fun p4(input: Int) : Int {
        var p4 = 0b0000

        p4 = p4.xor(key.getBit(input, 2, 4).shl(3))
        p4 = p4.xor(key.getBit(input, 4, 4).shl(2))
        p4 = p4.xor(key.getBit(input, 3, 4).shl(1))
        p4 = p4.xor(key.getBit(input, 1, 4).shl(0))

        return p4
    }

    override fun encrypt(input: ByteArray): ByteArray {
        val k1 = key.k1()
        val k2 = key.k2()
        val output = ByteArray(input.size)

        for (byte in input) {
            var ipl = 0b0000
            var ipr = 0b0000
            var op = 0b00000000
            val ip = inputPermitation(byte.toInt())

            for(i in 0..3) {
                ipl = ipl.xor(key.getBit(ip, (4 + i)).shl(i))
            }

            for(i in 0..3) {
                ipr = ipr.xor(key.getBit(ip, i).shl(i))
            }

            op = expandPermutate(ipr)

            var xorrh = 0b0000
            var xorlh = 0b0000
            val xor = op.xor(k1)

            for(i in 0..3) {
                xorrh = xorrh.xor(key.getBit(xor, (4 + i)).shl(i))
            }

            for(i in 0..3) {
                xorlh = xorlh.xor(key.getBit(xor, i).shl(i))
            }

            var rowlh = 0b00
            rowlh = rowlh.xor(key.getBit(xorlh, 1, 4).shl(1))
            rowlh = rowlh.xor(key.getBit(xorlh, 4, 4).shl(0))

            var columnlh = 0b00
            columnlh = columnlh.xor(key.getBit(xorlh, 2, 4).shl(1))
            columnlh = columnlh.xor(key.getBit(xorlh, 3, 4).shl(0))

            var rowrh = 0b00
            rowrh = rowrh.xor(key.getBit(xorlh, 1, 4).shl(1))
            rowrh = rowrh.xor(key.getBit(xorlh, 4, 4).shl(0))

            var columnrh = 0b00
            columnrh = columnrh.xor(key.getBit(xorlh, 2, 4).shl(1))
            columnrh = columnrh.xor(key.getBit(xorlh, 3, 4).shl(0))

            val s0output = s0[rowlh][columnlh]
            val s1output = s1[rowrh][columnrh]
            val join = s0output.shl(2).xor(s1output)
            val p4 = p4(join)
            val p4xor = p4.xor(ipl)
            val p4join = p4xor.shl(4).xor(ipr)
        }
    }

    override fun decrypt(input: ByteArray): ByteArray {
        TODO("not implemented") //To change body of created functions use File | Settings | File Templates.
    }
}