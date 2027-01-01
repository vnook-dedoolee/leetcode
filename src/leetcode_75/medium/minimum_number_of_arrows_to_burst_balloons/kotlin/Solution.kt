// https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.medium.minimum_number_of_arrows_to_burst_balloons.kotlin

class Solution {
    fun findMinArrowShots(points: Array<IntArray>): Int {
        if (points.isEmpty()) return 0

        val sorted = points.sortedBy { it[1] }

        var arrows = 1
        var arrowPos = sorted.first()[1]

        for (i in 1 until sorted.size) {
            val current = sorted[i]
            if (current[0] > arrowPos) {
                arrows++
                arrowPos = current[1]
            }
        }

        return arrows
    }
}