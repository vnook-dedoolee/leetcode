// https://leetcode.com/problems/counting-bits/description/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.easy.counting_bits.kotlin

class Solution {
    fun countBits(n: Int): IntArray {
        val result = mutableListOf<Int>()
        for (i in 0..n) {
            var x = i
            var cnt = 0
            while (x != 0) {
                x = x and (x - 1)
                cnt++
            }
            result.add(cnt)
        }
        return result.toIntArray()
    }
}