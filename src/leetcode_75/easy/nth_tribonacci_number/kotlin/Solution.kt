// https://leetcode.com/problems/n-th-tribonacci-number/description/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.easy.nth_tribonacci_number.kotlin

class Solution {
    fun tribonacci(n: Int): Int {
        var t0 = 0
        var t1 = 1
        var t2 = 1
        repeat (n) {
            val tn = t0 + t1 + t2
            t0 = t1
            t1 = t2
            t2 = tn
        }
        return t0
    }
}
