// https://leetcode.com/problems/min-cost-climbing-stairs/description/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.easy.min_cost_climbing_stairs.kotlin

class Solution {
    fun minCostClimbingStairs(cost: IntArray): Int {
        val n = cost.size
        val minCost = IntArray(n + 1)
        for (i in 2..n) {
            minCost[i] = minOf(
                minCost[i - 1] + cost[i - 1],
                minCost[i - 2] + cost[i - 2]
            )
        }
        return minCost[n]
    }
}
