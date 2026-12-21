// https://leetcode.com/problems/single-number/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.easy.single_number.kotlin

class Solution {
    fun singleNumber(nums: IntArray): Int {
        var result = 0
        for (i in nums) result = result xor i
        return result
    }
}