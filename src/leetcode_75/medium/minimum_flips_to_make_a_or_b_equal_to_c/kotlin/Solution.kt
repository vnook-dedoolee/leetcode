// https://leetcode.com/problems/minimum-flips-to-make-a-or-b-equal-to-c/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.medium.minimum_flips_to_make_a_or_b_equal_to_c.kotlin

class Solution {
    fun minFlips(a: Int, b: Int, c: Int): Int {
        var cnt = 0

        for (i in 0..31) {
            val ai = (a shr i) and 1
            val bi = (b shr i) and 1
            val ci = (c shr i) and 1

            if (ci == 1) {
                if (ai == 0 && bi == 0) cnt += 1
            } else {
                cnt += ai + bi
            }
        }

        return cnt
    }
}