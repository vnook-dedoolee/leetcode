// https://leetcode.com/problems/find-peak-element/description/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.medium.find_peak_element.kotlin

class Solution {
    fun findPeakElement(nums: IntArray): Int {

        var left = 0
        var right = nums.size - 1

        while (left < right) {
            val mid = left + (right - left) / 2

            if (nums[mid] < nums[mid + 1]) {
                left = mid + 1
            } else {
                right = mid
            }

        }

        return left
    }
}
