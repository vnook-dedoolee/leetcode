// https://leetcode.com/problems/house-robber/description/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.medium.house_robber.kotlin

class Solution {
    fun rob(nums: IntArray): Int {
        var rob1 = 0
        var rob2 = 0
        for (i in nums.indices) {
            val max = maxOf(rob2, rob1 + nums[i])
            rob1 = rob2
            rob2 = max
        }
        return rob2
    }
}
