// https://leetcode.com/problems/maximum-subsequence-score/description/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.medium.maximum_subsequence_score.kotlin

import java.util.PriorityQueue

class Solution {
    fun maxScore(nums1: IntArray, nums2: IntArray, k: Int): Long {
        val n = nums1.size
        val order = (0 until n).sortedByDescending { nums2[it] }

        val heap = PriorityQueue<Int>()
        var sum = 0L
        var max = 0L

        for (i in order) {
            heap.add(nums1[i])
            sum += nums1[i]

            if (heap.size > k) {
                sum -= heap.poll()
            }

            if (heap.size == k) {
                max = maxOf(max, sum * nums2[i])
            }
        }

        return max
    }
}
