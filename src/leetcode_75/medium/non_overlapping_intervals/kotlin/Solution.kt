// https://leetcode.com/problems/non-overlapping-intervals/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.medium.non_overlapping_intervals.kotlin

class Solution {
    fun eraseOverlapIntervals(intervals: Array<IntArray>): Int {
        if (intervals.isEmpty()) return 0

        val sorted = intervals.sortedBy { it[1] }

        var result = 0
        var prevEnd = sorted.first()[1]

        for (i in 1 until sorted.size) {
            val current = sorted[i]
            if (current[0] < prevEnd) {
                result++
            } else {
                prevEnd = current[1]
            }
        }

        return result
    }
}