// https://leetcode.com/problems/total-cost-to-hire-k-workers/description/?envType=study-plan-v2&envId=leetcode-75

package leetcode_75.medium.total_cost_to_hire_k_workers.kotlin

import java.util.PriorityQueue

class Solution {
    fun totalCost(costs: IntArray, k: Int, candidates: Int): Long {
        val n = costs.size
        var left = 0
        var right = n - 1

        val leftHeap = PriorityQueue<Int>()
        val rightHeap = PriorityQueue<Int>()

        while (left < candidates && left <= right) {
            leftHeap.offer(costs[left++])
        }
        var cnt = 0
        while (cnt < candidates && left <= right) {
            rightHeap.offer(costs[right--])
            cnt++
        }

        var result = 0L

        for (i in 0 until k) {
            val candidate1 = if (leftHeap.isNotEmpty()) leftHeap.peek() else Int.MAX_VALUE
            val candidate2 = if (rightHeap.isNotEmpty()) rightHeap.peek() else Int.MAX_VALUE

            if (candidate1 <= candidate2) {
                result += leftHeap.poll()
                if (left <= right) {
                    leftHeap.offer(costs[left++])
                }
            } else {
                result += rightHeap.poll()
                if (left <= right) {
                    rightHeap.offer(costs[right--])
                }
            }
        }

        return result
    }
}
